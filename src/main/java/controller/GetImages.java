package controller;

import java.sql.*;
import util.*;
import model.*;
import java.io.IOException;
import java.io.OutputStream;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/GetImages")
public class GetImages extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection con=null;
	PreparedStatement pre=null;
	Statement sta=null;
	ResultSet set=null;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		String action=request.getParameter("action");
		switch(action) {
		case "displayItemsToCheck":{
			try {
				getItemsPhoto(request,response);
			} catch (ClassNotFoundException | SQLException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "displayRestaurantPhoto":{
			try {
				getRestaurantPhoto(request,response);
			} catch (ClassNotFoundException | SQLException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "displayAdsPhoto":{
			try {
				getAdsPhoto(request,response);
			} catch (ClassNotFoundException | SQLException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		}
	}

	public void getAdsPhoto(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, IOException {
		System.out.println("Starting getAdsPhoto.");
		int id=Integer.parseInt(request.getParameter("ads_id"));
		String sql="select ads_photo from ads where ads_id="+id;
		con=DBConnection.openConnection();
		pre=con.prepareStatement(sql);
		set=pre.executeQuery();
		if(set.next()) {
			byte[] photoBytes = set.getBytes("ads_photo");
			response.setContentType("image/jpg");
			OutputStream out=response.getOutputStream();
			out.write(photoBytes);
		}
		System.out.println("successfully displayed Ads Photo.");
	}

	public void getRestaurantPhoto(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, IOException {
		System.out.println("Starting getRestaurant Photo.");
		int id=Integer.parseInt(request.getParameter("res_id"));
		String sql="select restaurant_photo from restaurant where restaurant_id="+id;
		con=DBConnection.openConnection();
		pre=con.prepareStatement(sql);
		set=pre.executeQuery();
		if(set.next()) {
			byte[] photoBytes = set.getBytes("restaurant_photo");
			response.setContentType("image/jpg");
			OutputStream out=response.getOutputStream();
			out.write(photoBytes);
		}
		System.out.println("successfully displayed Restaurant Photo.");
	}

	public void getItemsPhoto(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, IOException {
		System.out.println("Starting getImages.");
		int id=Integer.parseInt(request.getParameter("item_Id"));
		int resId=Integer.parseInt(request.getParameter("res_id"));
		String sql="select items_photo from items where items_id=? and restaurant_id="+resId;
		con=DBConnection.openConnection();
		pre=con.prepareStatement(sql);
		pre.setInt(1,id);
		set=pre.executeQuery();
		if(set.next()) {
			byte[] photoBytes = set.getBytes("items_photo");
			response.setContentType("image/jpg");
			OutputStream out=response.getOutputStream();
			out.write(photoBytes);
		}
		System.out.println("successfully displayed images.");
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
