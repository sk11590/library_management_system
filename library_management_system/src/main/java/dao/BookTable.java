package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class BookTable {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/library_management_system";
            String user = "postgres";
            String password = "root";

            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();

            String bookTable = 
                "CREATE TABLE IF NOT EXISTS book (" +
                "book_id SERIAL PRIMARY KEY, " +
                "title VARCHAR(30), " +
                "author VARCHAR(30), " +
                "price NUMERIC(10,2), " +
                "published_date DATE, " +
                "issue_date DATE, " +
                "status VARCHAR(15), " +
                "library_id INT, " +
                "FOREIGN KEY (library_id) REFERENCES library(library_id)" +
                ");";

            statement.execute(bookTable);

            System.out.println("Book table created successfully!");

            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
