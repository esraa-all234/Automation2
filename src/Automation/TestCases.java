package Automation;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.sql.Statement;
import java.sql.Connection;

//be carefull when i use the import 
class TestCases {

	
	Connection con;
	Statement stmt; 
	ResultSet rs;
	@BeforeTest
	public void MySetup() throws SQLException
	{
		
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels","root","asa113355");
	}
	
	@Test
	public void CreateData()
	{
		
	}
	@Test
	public void ReadData()
	{
		
	}
	@Test
	public void UpdateData()
	{
		
	}
	@Test
	public void DeleteData()
	{
		
	}
}
