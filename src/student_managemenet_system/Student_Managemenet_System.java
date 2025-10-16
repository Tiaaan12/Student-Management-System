/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student_managemenet_system;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.InputStream;

/**
 *
 * @author cvdev
 */
public class Student_Managemenet_System {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
       try {
        Properties p = new Properties();
        InputStream input = Student_Managemenet_System.class.getClassLoader().getResourceAsStream("student_managemenet_system/dbConfig.properties");
        if(input != null) {
            p.load(input);
        
        String url = p.getProperty("db.url");
        String user = p.getProperty("db.user");
        String password = p.getProperty("db.password");
           Connection con = DriverManager.getConnection(url, user, password);
           System.out.println("Database connected!");
           
           String query = "SELECT * FROM studentinfo";
           Statement stmt = con.createStatement();
           ResultSet rs = stmt.executeQuery(query);
           System.out.println("---- Students Information -----");
           
           ResultSetMetaData metaData = rs.getMetaData();
           int columnCount = metaData.getColumnCount() + 1;
           
           for(int i = 1; i < columnCount; i++) {
               System.out.print(metaData.getColumnName(i) + "\t\t");
           }
           System.out.println();
           while(rs.next()) {
               for(int i = 1; i < columnCount; i++) {
                   System.out.print(rs.getString(i) + "\t");
               }
               System.out.println();
           }
       }
        else {
            System.out.println("This file is null!");
        }
        
       }
       catch(Exception e) {
           System.out.println("Connection failed! " + e.getMessage());
       }
       
      
       
    }
    
}
