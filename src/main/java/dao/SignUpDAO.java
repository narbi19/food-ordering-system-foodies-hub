package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Member;
import util.DBConnection;

public class SignUpDAO {
	Connection connection = null;
	Member member = null;
	PreparedStatement pre = null;
	
	public void save(Member member) throws SQLException, ClassNotFoundException {
		String str ="insert into member(member_name,phone_number,ucsy_mail,password) values(?,?,?,?);";
		connection = DBConnection.openConnection();
		pre = connection.prepareStatement(str);
		pre.setString(1, member.getMember_name());
		pre.setLong(2, member.getPhone_number());
		pre.setString(3, member.getUcsy_mail());
		pre.setString(4, member.getPassword());
		int rowinserted = pre.executeUpdate();
		if(rowinserted >0) {
			System.out.println("Sign Up Successfully");
		}
		updateMemberCount();
	}
	
	public void updateMemberCount() throws ClassNotFoundException, SQLException {
		connection=DBConnection.openConnection();
		String sql="UPDATE website SET user_count = user_count + 1 WHERE website_id=1;";
		pre=connection.prepareStatement(sql);
		pre.executeUpdate();
		System.out.println("Update member count;");
	}
}

