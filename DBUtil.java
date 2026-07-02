package com.wipro.book.util;

import java.sql.Connection;
import java.sql.DriverManager;
public class DBUtil {

    public static Connection getConnection() {

        try {
            System.out.println("Inside getConnection()");

            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521/xe",
                    "system",
                    "ksjaisurya24");

            System.out.println("Connection Successful: " + con);

            return con;

        } catch (Exception e) {
            System.out.println("Connection Failed");
            e.printStackTrace();
            return null;
        }
    }
}