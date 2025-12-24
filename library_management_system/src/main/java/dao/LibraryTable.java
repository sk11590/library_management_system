package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class LibraryTable {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url="jdbc:postgresql://localhost:5432/library_management_system";
			String user="postgres";
			String password="root";
			Connection connection=DriverManager.getConnection(url,user,password);
			Statement statement =connection.createStatement();
			String libraryTable="create table library(library_id int primary key,library_location varchar(30) ,library_name varchar(30) ,email varchar(40) ,phone bigint ,librarian_name varchar(30) )";
			statement.execute(libraryTable);
}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			
		}
		System.out.println("Library Table is created");
}
}
