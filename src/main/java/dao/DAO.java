package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DAO {
    public static Connection con;

    public DAO(){
        if(con == null){
        	String dbUrl = "jdbc:mysql://localhost:3306/library_db?useSSL=false&serverTimezone=Asia/Ho_Chi_Minh";
            String dbClass = "com.mysql.cj.jdbc.Driver"; 
            String dbUser = "root";
            String dbPass = "NDa27072004"; 

            try {
                Class.forName(dbClass);
                con = DriverManager.getConnection (dbUrl, dbUser, dbPass);
            }catch(Exception e) {
                e.printStackTrace();
            }
        }
    }
}