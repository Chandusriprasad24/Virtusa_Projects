package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBConnection;
import model.User;


public class UserDAO {
    public void registerUser(User user){
        String query="Insert into users (user_id,name,username,password) values (?,?,?,?)";

        try (Connection conn=DBConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(query)){
            ps.setInt(1,user.getUserId());
            ps.setString(2,user.getName());
            ps.setString(3,user.getUsername());
            ps.setString(4,user.getPassword());

            ps.executeUpdate();

            System.out.println("User registered successfully");
        }catch (Exception e){
            e.printStackTrace();

        }
    }
    public boolean login(String username,String password){
        String query="Select * from users where username=? and password=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps=conn.prepareStatement(query)){
            ps.setString(1,username);
            ps.setString(2,password);

            ResultSet rs=ps.executeQuery();
            boolean result=rs.next();
            return result;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;

    }
}
