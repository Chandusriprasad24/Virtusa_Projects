package util;
import java.sql.Connection;
import util.DBConnection;

public class TestDb {
    public static void main(String[] args){
        Connection connection= DBConnection.getConnection();
        if (connection!=null){
            System.out.println("Connected to database successfully");
        }else{
            System.out.println("Connection to database failed");
        }
    }
}
