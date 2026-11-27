package controller;

import dao.*;
import model.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UserController")
public class UserController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	RequestDispatcher dis=null;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		request.setCharacterEncoding("UTF-8");
		String action=request.getParameter("action");
		if(action.equalsIgnoreCase("login")) {
			action="doFast";
		}
		
		switch(action) {
		case "doFast":{
			try {
				doFast(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		}
	}

	public void doFast(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		showRestaurant(request,response);
		
		dis=request.getRequestDispatcher("userIndex.jsp");
		dis.forward(request, response);
	}

	public void showRestaurant(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Show Restaurants started.");
		List<Restaurant_Owner> resList=new ArrayList<>();
		resList=UserDAO.getRestaurants();
		request.setAttribute("resList", resList);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
