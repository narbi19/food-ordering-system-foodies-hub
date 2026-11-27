package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import util.DBConnection;

public class LogInDAO {
	Connection connection = null;
	PreparedStatement pre = null;
	Statement st = null;
	ResultSet resultset = null;
	String username,password;
	String rName;
	
	public boolean searchInUser(String name,String psw) throws SQLException, ClassNotFoundException {
		boolean flag = false;
		connection = DBConnection.openConnection();
		String str = "select* from member;";
		st = connection.createStatement();
		resultset = st.executeQuery(str);
		while(resultset.next()) {
			username = resultset.getString("member_name");
			password = resultset.getString("password");
			
			if(username.equals(name) && password.equals(psw)){
				flag = true;
				System.out.println("Correct Member!");
			}
		}
		return flag;
	}
	
	
	public boolean searchInOwner(String name,String psw) throws SQLException, ClassNotFoundException {
		boolean flag = false;
		connection = DBConnection.openConnection();
		String str = "select* from owner;";
		st = connection.createStatement();
		resultset = st.executeQuery(str);
		while(resultset.next()) {
			rName = resultset.getString("owner_name");
			password = resultset.getString("password");
			
			if(rName.equals(name) && password.equals(psw)){
				flag = true;
				System.out.println("Correct Restaurateur!");
			}
		}
		return flag;
	}


	public boolean searchAdmin(String userName, String psw) throws ClassNotFoundException, SQLException {
		boolean flag = false;
		connection = DBConnection.openConnection();
		String str = "select* from admin;";
		st = connection.createStatement();
		resultset = st.executeQuery(str);
		while(resultset.next()) {
			rName = resultset.getString("admin_name");
			password = resultset.getString("password");
			
			if(rName.equals(userName) && password.equals(psw)){
				flag = true;
				System.out.println("Correct Admin!");
			}
		}
		return flag;
	}
	
}

