package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class CreateConnection {
	public static void main(String[] args) {
		getConnection();
		System.out.println("connection is created");
	}
	
		public static Connection getConnection() {
			try {
		Class.forName("org.postgresql.Driver");
		return DriverManager.getConnection("jdbc:postgresql://localhost:5432/library_management_system","postgres","root");
	
	} 
	
	catch (Exception e) {
		e.printStackTrace();
		
	}
	
	return null;
		}}