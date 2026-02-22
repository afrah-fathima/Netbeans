/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.afrahfathima.webapp.mavenproject1;
import java.sql.*;
/**
 *
 * @author afrahfathima
 */
public class Mavenproject1 {



    public static void main(String[] args) {
        try {
            // Establish the connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost/db_name", "root", "password");
            Statement s = con.createStatement();

            // Create table if not exists
            s.execute("create table if not exists emp2 ( stud_id integer, stud_name varchar(20), stud_address varchar(30) )");
            System.out.println("Table created or already exists.");

            // Insert records
            s.execute("insert into emp2 values(1, 'Arman', 'Delhi')");
            s.execute("insert into emp2 values(2, 'Robert', 'Canada')");
            s.execute("insert into emp2 values(3, 'Ahuja', 'Karnal')");
            System.out.println("Records inserted.");

            // Read records
            ResultSet rs = s.executeQuery("select * from emp2");
            System.out.println("Reading records:");
            while (rs.next()) {
                System.out.println("Id: " + rs.getInt(1) + ", Name: " + rs.getString(2) + ", Address: " + rs.getString(3));
            }

            // Update a record
            s.execute("update emp2 set stud_address = 'USA' where stud_id = 2");
            System.out.println("Record updated for ID 2.");

            // Delete a record
            s.execute("delete from emp2 where stud_id = 3");
            System.out.println("Record deleted for ID 3.");

            // Read records again to verify changes
            rs = s.executeQuery("select * from emp2");
            System.out.println("Records after update and delete:");
            while (rs.next()) {
                System.out.println("Id: " + rs.getInt(1) + ", Name: " + rs.getString(2) + ", Address: " + rs.getString(3));
            }

            // Close connections
            s.close();
            con.close();
        } catch (SQLException err) {
            System.out.println("ERROR: " + err);
        }
    }
}