package Modelo.UTILS;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class ConnexionDB {
	
     private static String ruta = "resources/ConexionDB.txt";
     
     public static Connection getConnection() throws SQLException{
    	 String user = "";
         String path = "";
         String password = "";
    	 try {
             FileReader fr = new FileReader(ruta);
             BufferedReader br = new BufferedReader(fr);

             String line;
             while ((line = br.readLine()) != null) {
                 if (line.startsWith("db.user=")) {
                     user = line.substring("db.user=".length()).trim();
                 } else if (line.startsWith("db.url=")) {
                     path = line.substring("db.url=".length()).trim();
                 } else if (line.startsWith("db.password=")) {
                     password = line.substring("db.password=".length()).trim();
                 }
             }

             br.close();

         } catch (IOException e) {
             e.printStackTrace();
         }
    	 return DriverManager.getConnection(path,user,password);
     }
    

	
	
	
}

