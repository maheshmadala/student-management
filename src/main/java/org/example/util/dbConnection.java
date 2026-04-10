package org.example.util;
import java.sql.Connection;
import java.sql.DriverManager;

    public class dbConnection {

        public static Connection getConnection() {
            try {
                Class. forName("org.postgresql.Driver");
                return DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/student_db",
                        "postgres",
                        "Maheshsql@123"
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
    }

