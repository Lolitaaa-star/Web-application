/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataBase;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection con = ConexionDB.conect();

            System.out.println("¡Correct connection!");
            System.out.println("Data base: " + con.getCatalog());

            con.close();

        } catch (Exception e) {
            System.out.println("Error to connect:");
            e.printStackTrace();
        }
    }
}