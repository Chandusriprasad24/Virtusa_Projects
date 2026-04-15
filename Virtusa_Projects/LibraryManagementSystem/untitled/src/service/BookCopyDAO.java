package service;
import java.sql.Connection;
import util.DBConnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class BookCopyDAO {
    public void addBookCopy(int book_id,int noOfCopies){
        String query="insert into book_copies (copy_id,book_id,available) values (?,?,?)";

        try (Connection conn=DBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(query)){
            for (int i=0;i<noOfCopies;i++){
                int copy_id=getNextCopyId(conn);

                ps.setInt(1,copy_id);
                ps.setInt(2,book_id);
                ps.setBoolean(3,true);

                ps.executeUpdate();

            }
            System.out.println(noOfCopies+" Copies added Successfully");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    private int getNextCopyId(Connection conn){
        String query="Select max(copy_id) from book_copies";

        try (PreparedStatement ps=conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery()){

            if (rs.next()){
                return rs.getInt(1)+1;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return 1;
    }
}
