package com.codeway.daoTemplate.sample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.codeway.daoTemplate.utils.TemplateDataSource;

/*
*
* @Author Abhishek.Pandey
*/
public class MyDataSource implements TemplateDataSource {

	private static final String DB_DRIVER = "com.mysql.jdbc.Driver";
	private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb?zeroDateTimeBehavior=convertToNull&useSSL=false";
	private static final String DB_USER = "root";
	private static final String DB_PASSWORD = "";

	@Override
	public Connection getConnection() throws Exception {
		Class.forName(DB_DRIVER);
		return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
	}

	@Override
	public void closeConnection(Connection con) {
		if (con == null) {
			return;
		}
		try {
			con.close();
		} catch (SQLException e) {
			System.err.println("Gagal menutup koneksi database: " + e.getMessage());
		}
	}
}
