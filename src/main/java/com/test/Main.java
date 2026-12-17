package com.test;

import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    static void main() {
//        IO.println(String.format("Hello and welcome!"));
//
//        IO.println(String.format("Hello and welcome!"));

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:33060/test_db?useSSL=false&allowPublicKeyRetrieval=true",
                    "testuser", "testtest");
            IO.println("Successful Connection");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
