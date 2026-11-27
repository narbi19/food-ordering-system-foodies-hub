package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Restaurant_Owner;
import util.DBConnection;

public class UserDAO {
	public static Connection con = null;
	public static PreparedStatement pre = null;
	public static Statement sta = null;
	public static ResultSet set = null;

	public static List<Restaurant_Owner> getRestaurants() throws ClassNotFoundException, SQLException {
		System.out.println("Get Res DaO.");
		List<Restaurant_Owner> resList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from restaurant;";
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Restaurant_Owner res=new Restaurant_Owner();
			res.setRestaurant_name(set.getString("restaurant_name"));
			res.setRestaurant_id(set.getInt("restaurant_id"));
			res.setOperating_hour(set.getString("operating_hour"));
			res.setRes_phone(set.getLong("phone_number"));	
			System.out.println(set.getLong("phone_number"));
			resList.add(res);
		}
		return resList;
	}

}
