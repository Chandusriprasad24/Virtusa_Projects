package service;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Book;
import util.DBConnection;
import java.sql.ResultSet;

public class BookDAO {
    public void addBook(Book book){
        String query = "Insert into books (book_id,title,author) values (?,?,?)";
        try (Connection connection= DBConnection.getConnection();
             PreparedStatement ps=connection.prepareStatement(query)){
            ps.setInt(1,book.getBookId());
            ps.setString(2,book.getTitle());
            ps.setString(3,book.getAuthor());

            ps.executeUpdate();
            System.out.println("Book inserted into database");

        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void viewBooks(){
        String query = "select * from books";
        try (Connection conn=DBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(query);
            ResultSet rs=ps.executeQuery()){
            boolean found=false;
            while (rs.next()){
                int book_id=rs.getInt("book_id");
                String title=rs.getString("title");
                String author=rs.getString("author");

                System.out.println("BookId : "+book_id+" Title: "+title+" author: "+author);
                found=true;
            }
            if (!found){
                System.out.println("No books found");
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public void searchBook(String keyword){
        String query="select * from books where title like ? or author like ?";

        try (Connection conn=DBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(query)){
            String key="%"+keyword+"%";

            ps.setString(1,key);
            ps.setString(2,key);

            ResultSet rs=ps.executeQuery();

            boolean found=false;
            while (rs.next()){
                int book_id=rs.getInt("book_id");
                String title=rs.getString("title");
                String author=rs.getString("author");
                System.out.println("BookId : "+book_id+" Title: "+title+" author: "+author);
                found=true;

            }
            if (!found){
                System.out.println("No books found");
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
