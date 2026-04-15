package service;

import java.sql.Connection;
import java.sql.PreparedStatement;

import util.DBConnection;
import java.sql.ResultSet;
import java.time.LocalDate;



public class TransactionsDAO {
    public void issueBook(int user_id,int book_id){


        try(Connection conn=DBConnection.getConnection()){

            // checking th user availablity
            String userCheck="select * from users where user_id=?";
            PreparedStatement ps=conn.prepareStatement(userCheck);
            ps.setInt(1,user_id);
            ResultSet rs=ps.executeQuery();
            if (!rs.next()){
                System.out.println("User not found");
                return;
            }

            // Checking for the copy availability
            String copyCheck="select * from book_copies where book_id=? and available=true limit 1";
            PreparedStatement ps1=conn.prepareStatement(copyCheck);
            ps1.setInt(1,book_id);
            ResultSet rscopies=ps1.executeQuery();
            if (!rscopies.next()){
                System.out.println("Copies not Available");
                return;
            }
            int copy_id=rscopies.getInt("copy_id");

            // update the status of copy of books
            String updateQ="update book_copies set available=false where copy_id=?";
            PreparedStatement ps2=conn.prepareStatement(updateQ);
            ps2.setInt(1,copy_id);
            ps2.executeUpdate();

            //Inserting into transactions

            String transactionQ="Insert into transactions(transaction_id,user_id,book_id,copy_id,issue_date,return_date) values (?,?,?,?,?,?)";
            PreparedStatement ps3=conn.prepareStatement(transactionQ);
            int transaction_id=getNextTransactionId(conn);
            ps3.setInt(1,transaction_id);
            ps3.setInt(2,user_id);
            ps3.setInt(3,book_id);
            ps3.setInt(4,copy_id);
            ps3.setDate(5,java.sql.Date.valueOf(LocalDate.now()));
            ps3.setDate(6,null);

            ps3.executeUpdate();
            System.out.println("Book Issued Successfully (Copy Id: "+copy_id+")");
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    public int getNextTransactionId(Connection conn){
        String query="select max(transaction_id) from transactions";

        try (PreparedStatement ps=conn.prepareStatement(query);
             ResultSet rs=ps.executeQuery()){
            if (rs.next()){
                return rs.getInt(1)+1;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return 1;
    }
    public void returnBook(int copy_id){
        try(Connection conn=DBConnection.getConnection()){

            // Find transaction
            String finalTransactionQ="select * from transactions where copy_id=? and return_date is Null";
            PreparedStatement ps=conn.prepareStatement(finalTransactionQ);
            ps.setInt(1,copy_id);
            ResultSet rs=ps.executeQuery();

            if (!rs.next()){
                System.out.println("Book was already returned or Book not issued");
                return ;
            }
            int  transaction_id=rs.getInt("transaction_id");
            LocalDate issue_date=rs.getDate("issue_date").toLocalDate();
            LocalDate return_date=LocalDate.now();

            // update return date
            String updateQ="update transactions set return_date=? where transaction_id=?";
            PreparedStatement ps1=conn.prepareStatement(updateQ);
            ps1.setDate(1,java.sql.Date.valueOf(return_date));
            ps1.setInt(2,transaction_id);
            ps1.executeUpdate();

            // Mark copy as available
            String updateCopy="update book_copies set available=true where copy_id=?";
            PreparedStatement ps2=conn.prepareStatement(updateCopy);
            ps2.setInt(1,copy_id);

            ps2.executeUpdate();

            // calculate fine
            long days=java.time.temporal.ChronoUnit.DAYS.between(issue_date,return_date);
            double fine=0.0;
            if (days>7){
                fine = (days - 7)*5.0;

            }
            System.out.println("Book returned Successfully (Copy ID: " + copy_id + ")");
            System.out.println("Fine: ₹"+fine);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
