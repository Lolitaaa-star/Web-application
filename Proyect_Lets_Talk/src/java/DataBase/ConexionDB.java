/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author lgome
 */
public class ConexionDB {
    private static final String url =
        "jdbc:sqlserver://localhost:1433;"
        + "databaseName=Proyect_lets_talk;"
        + "encrypt=true;"
        + "trustServerCertificate=true;";
    
    private static final String user = "appUser";
    private static final String password = "1234";


    public static Connection conect() throws SQLException, ClassNotFoundException {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(url, user, password);
    }
}
