/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import com.mysql.cj.jdbc.MysqlDataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author victo
 */
public class KoneksiDB {
    static Connection con;
    
    public static  Connection getCon()
    {
        if(con == null)
        {
            MysqlDataSource data = new MysqlDataSource();
            data.setDatabaseName("inventariskantor");
            data.setUser("root");
            data.setPassword("");
            try
            {
                con = data.getConnection();
                System.out.println("koneksi berhasil");
            }catch(SQLException e)
            {
                System.out.println("tidak konek");
            }
        }
        return con;
    }
}



//package DAO;

//import java.sql.Connection;
//import java.sql.DriverManager;
/**
 *
 * @author Thinkpad
 */
//public class KoneksiDB {
    
//    public static Connection getCon()
 //   {
 //       try{
//            Class.forName("com.mysql.jdbc.Driver");
//            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/inventariskantor?useSSL=false","root","");
//            return con;
//        }
//        catch(Exception e){
//        System.out.println(e);
 //       return null;
 //       }
 //   
 //   } 
 //   
//}
