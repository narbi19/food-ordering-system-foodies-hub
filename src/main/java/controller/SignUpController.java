package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.SignUpDAO;
import model.Member;


@WebServlet("/SignUpController")
public class SignUpController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    SignUpDAO signup_dao;
    RequestDispatcher dispatcher = null;
    Member member = new Member();
    
    public SignUpController() {
        signup_dao = new SignUpDAO();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		String action = request.getParameter("action");
		if(action == null) {
			dispatcher = request.getRequestDispatcher("signUp.jsp");
			dispatcher.forward(request,response);
		}
		else {
			doPost(request,response);
			
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		member.setMember_name(request.getParameter("name"));
		System.out.println(member.getMember_name());
		member.setPhone_number(Long.parseLong(request.getParameter("phoneNo")));
		member.setUcsy_mail(request.getParameter("email"));
		member.setPassword(request.getParameter("password"));
		try {
			signup_dao.save(member);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		request.setAttribute("MSG", "Sign Up successfully. Thanks for join us.");
		dispatcher=request.getRequestDispatcher("logIn.jsp");
		dispatcher.forward(request,response);
	}
	

}