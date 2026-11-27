package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.LogInDAO;
import dao.OwnerDAO;
import model.Restaurant_Owner;

@WebServlet("/LogInController")
public class LogInController extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
       RequestDispatcher dispatcher= null;
       LogInDAO login_dao = null;
       String username,password;
       
    public LogInController() {
        login_dao = new LogInDAO();
    }
    

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
		
		
		
		String action=request.getParameter("action");
		System.out.println(action);
		username = request.getParameter("name");
	    password = request.getParameter("password");
		if(action==null) {
			dispatcher=request.getRequestDispatcher("logIn.jsp");
			dispatcher.forward(request, response);
		}else if(action.equals("login")) {
			 try {
				getLogin(request,response);
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ServletException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		else {
			dispatcher = request.getRequestDispatcher("logIn.jsp");
			dispatcher.forward(request, response);
		}
	}
	
	
	public void getLogin(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		  response.setContentType("text/html");
	 	  HttpSession session=request.getSession();
		if(login_dao.searchInUser(username, password)==true) {
			System.out.println("Success");
	  	    session.setAttribute("password",password);
	  	    session.setAttribute("userName",username );
			dispatcher= request.getRequestDispatcher("UserController");
			dispatcher.forward(request, response);
		}
		else if(login_dao.searchInOwner(username,password)==true){
			session.setAttribute("ownerpassword",password);
		  	session.setAttribute("ownerName",username );
		  	session.setAttribute("action", null);
			dispatcher = request.getRequestDispatcher("OwnerController");
			dispatcher.forward(request, response);
		}else if(login_dao.searchAdmin(username,password)==true) {
			session.setAttribute("adminPassword", password);
			session.setAttribute("adminName", username);
			dispatcher = request.getRequestDispatcher("AdminController");
			dispatcher.forward(request, response);
		}
		else {
			request.setAttribute("Message", "Invalid Log In");
	        dispatcher= request.getRequestDispatcher("logIn.jsp");
	        dispatcher.forward(request, response);
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
