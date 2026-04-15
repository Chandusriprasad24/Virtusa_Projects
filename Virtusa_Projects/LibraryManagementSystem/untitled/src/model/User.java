package model;

public class User {
    private int userId;
    private String name;
    private String username;
    private String password;

    public User(int userId ,String name){
        this.userId = userId;
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public int getUserId(){
        return userId;
    }
    public String getUsername(){
        return username;
    }
    public  String getPassword(){
        return password;
    }
    @Override
    public String toString(){
        return "User Id: "+userId +" Name: "+name;
    }

}
