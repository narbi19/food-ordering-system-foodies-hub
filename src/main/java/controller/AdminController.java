package controller;

import model.*;
import dao.*;
import java.util.*;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/AdminController")
@MultipartConfig
public class AdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	RequestDispatcher dis=null;
	Restaurant_Owner resO=new Restaurant_Owner();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		request.setCharacterEncoding("UTF-8");
		
		String action=request.getParameter("action");
		
		System.out.println("action:"+action);
		if(action.equalsIgnoreCase("login")) {
			action="doFast";
		}
		System.out.println("Second action:"+action);
		switch(action) {
		case "doFast":{
			try {
				doFast(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "addNewRestaurant":{
			try {
				addNewRestaurant(request,response);
			} catch (ClassNotFoundException | IOException | ServletException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "restaurantDetails":{
			try {
				showRestaurantDetail(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "addNewAds":{
			try {
				addNewAds(request,response);
			} catch (ClassNotFoundException | IOException | ServletException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		}
	}

	public void doFast(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		System.out.println("Starting Do Fast Method.");
		showWebsiteInfo(request,response);
		showRestaurants(request,response);
		showMember(request,response);
		showAds(request,response);
		showMsg(request,response);
		showProfit(request,response);
		
		dis=request.getRequestDispatcher("admin.jsp");
		dis.forward(request, response);
	}

	public void showWebsiteInfo(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Show Website Info started");
		List<Website> website=new ArrayList<>();
		List<Developer> developers=new ArrayList<>();
		website=AdminDAO.getWebsiteInfo();
		developers=AdminDAO.getDevelopers();
		request.setAttribute("websiteList", website);
		request.setAttribute("developersList", developers);
	}
	
	public void showRestaurants(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Show Restaurants started.");
		List<Restaurant_Owner> resList=new ArrayList<>();
		resList=AdminDAO.getRestaurants();
		request.setAttribute("resList", resList);
	}
	
	public void showMember(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Show Member started.");
		List<Member> memberList=new ArrayList<>();
		memberList=AdminDAO.getMembers();
		request.setAttribute("memberList", memberList);
	}
	
	public void showAds(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Show Ads started.");
		List<Ads> adsList=new ArrayList<>();
		adsList=AdminDAO.getads();
		request.setAttribute("adsList", adsList);
	}
	
	public void showMsg(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Show Msg started.");
		List<Message> msgList=new ArrayList<>();
		msgList=AdminDAO.getMsg();
		if(msgList==null || msgList.isEmpty()) {
			request.setAttribute("msg", "There is no message from user.");
		}else {
			request.setAttribute("messageList",msgList);
		}
	}
	
	public void showProfit(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		Profit profit=new Profit();
		profit=AdminDAO.getProfit();
		request.setAttribute("profit", profit);
	}
	
	public void addNewRestaurant(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, ClassNotFoundException, SQLException {
		Restaurant_Owner res_O=new Restaurant_Owner();
		res_O.setRestaurant_name(request.getParameter("res_name"));
		res_O.setOperating_hour(request.getParameter("op_hour"));
		res_O.setOwner_name(request.getParameter("owner_name"));
		res_O.setOwner_mail(request.getParameter("email"));
		res_O.setPhone_number(Long.parseLong(request.getParameter("phone_number")));
		res_O.setOwner_password(request.getParameter("psw"));
		res_O.setRes_phone(Long.parseLong(request.getParameter("res_phone")));
		
		InputStream fileContent = null;
        Part filePart = request.getPart("res_photo");
        if (filePart != null) {
            fileContent = filePart.getInputStream();
            res_O.setRestaurant_photo(fileContent);
        }
        
        AdminDAO.addNewRestaurant(res_O);
        System.out.println("Successfully added new restaurant and owner.");
		doFast(request,response);
	}
	
	public void addNewAds(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, ClassNotFoundException, SQLException {
		System.out.println("Add New Ads:");
		Ads ads=new Ads();
		ads.setAds_header(request.getParameter("ads_header"));
		ads.setAds_body(request.getParameter("ads_body"));
		ads.setAds_profit(Integer.parseInt(request.getParameter("ads_profit")));
		ads.setDue_date(request.getParameter("due_date"));
		
		InputStream fileContent = null;
        Part filePart = request.getPart("ads_photo");
        if (filePart != null) {
            fileContent = filePart.getInputStream();
            ads.setAds_photo(fileContent);
        }
        
        AdminDAO.addNewAds(ads);
        System.out.println("Successfully add new Ads.");
        doFast(request,response);
		
	}
	
	public void showRestaurantDetail(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		System.out.println("Show Restaurant Detail started.");
		int res_id=Integer.parseInt(request.getParameter("res_id"));
		resO=AdminDAO.getRestaurantInfo(res_id);
		request.setAttribute("res", resO);
		
		displayMenu(request,response);
		displayOrder(request,response);
		displayBooking(request,response);
		displayFeedback(request,response);
		displayPromotion(request,response);
		displaySalesOverview(request,response);
		
		dis=request.getRequestDispatcher("/admin_restaurant.jsp");
		dis.forward(request, response);
	}
	
	public void displayMenu(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		System.out.println("DisplayItems is started.");
		List<Item> itemsList=new ArrayList<>();
		itemsList=AdminDAO.displayMenu(resO.getRestaurant_id());
		
		List<Item> breakfast=new ArrayList<>();
		List<Item> lunch=new ArrayList<>();
		List<Item> snack=new ArrayList<>();
		List<Item> drink=new ArrayList<>();
		
		if(itemsList==null || itemsList.isEmpty()) {
			request.setAttribute("menuMsg", "There is no Menus.");
		}else {
			itemsList.forEach(item->{
				if(item.getCategory().equals("Breakfast")) {
					breakfast.add(item);
				}else if(item.getCategory().equalsIgnoreCase("lunch")) {
					lunch.add(item);
				}else if(item.getCategory().equalsIgnoreCase("snack")) {
					snack.add(item);
				}else if(item.getCategory().equalsIgnoreCase("drink")) {
					drink.add(item);
				}
			});
		request.setAttribute("breakfastList", breakfast);
		request.setAttribute("lunchList", lunch);
		request.setAttribute("snackList", snack);
		request.setAttribute("drinkList", drink);
		System.out.println("Successfully displayed.");
		}
	}
	
	public void displayOrder(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Display Order started.");
		List<Voucher> Order =new ArrayList<>();
		Order=AdminDAO.displayOrder(resO.getRestaurant_id());
		if (Order == null || Order.isEmpty()) {
		    System.out.println("Order list is null or empty");
		    request.setAttribute("orderMsg", "There is no order now.");
		} else {
		    System.out.println("Order list has entries: " + Order.size());
		    request.setAttribute("orderList", Order);
		}
	}
	
	public void displayBooking(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Display Booking started.");
		List<Bookings> bookingList=new ArrayList<>();
		bookingList=AdminDAO.displayBooking(resO.getRestaurant_id());
		if (bookingList == null || bookingList.isEmpty()) {
		    System.out.println("Booking list is null or empty");
		    request.setAttribute("bookingMsg", "There is no bookings.");
		} else {
		    System.out.println("Booking list has entries: " + bookingList.size());
		    request.setAttribute("completedBookingList", bookingList);
		}
	}
	
	public void displayFeedback(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Feedback> feedList=new ArrayList<>();
		feedList=AdminDAO.displayFeedback(resO.getRestaurant_id());
		if(feedList==null || feedList.isEmpty()) {
			request.setAttribute("feedbackMsg", "There is no review for this restaurant.");
		}else {
			request.setAttribute("feedbackList", feedList);
		}
	}
	
	public void displayPromotion(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Promotions> promoList=new ArrayList<>();
		promoList=AdminDAO.displayPromotions(resO.getRestaurant_id());
		if(promoList==null || promoList.isEmpty()) {
			request.setAttribute("promotionMsg", "There is no promotion from this restaurant.");
		}else {
			request.setAttribute("promotionList", promoList);
			System.out.println("Successfully display promotion Lists.");
		}
	}
	
	public void displaySalesOverview(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Start display Sales Overview.");
		List<Sales> annualList=new ArrayList<>();
		List<Sales> monthlyList=new ArrayList<>();
		List<Sales> weeklyList=new ArrayList<>();
		List<Sales> dailyList=new ArrayList<>();
		List<SalesItem> weeklyItem=new ArrayList<>();
		List<SalesItem> monthlyItem=new ArrayList<>();
		annualList=AdminDAO.getAnnualSales(resO.getRestaurant_id());
		monthlyList=AdminDAO.getMonthlySales(resO.getRestaurant_id());
		weeklyList=AdminDAO.getWeeklySales(resO.getRestaurant_id());
		dailyList=AdminDAO.getDailySales(resO.getRestaurant_id());
		weeklyItem=AdminDAO.getWeeklyItem(resO.getRestaurant_id());
		monthlyItem=AdminDAO.getMonthlyItem(resO.getRestaurant_id());
		if(annualList==null || annualList.isEmpty()) {
			request.setAttribute("annualMsg", "There is nothing to show yet.");
		}else {
			request.setAttribute("annualList", annualList);
		}
		if(monthlyList==null || monthlyList.isEmpty()) {
			request.setAttribute("monthlyMsg", "There is nothing to show yet.");
		}else {
			request.setAttribute("monthlyList", monthlyList);
		}
		if(weeklyList==null || weeklyList.isEmpty()) {
			request.setAttribute("weeklyMsg", "There is nothing to show yet.");
		}else {
			request.setAttribute("weeklyList", weeklyList);
		}
		if(dailyList==null || dailyList.isEmpty()) {
			request.setAttribute("dailyMsg", "There is nothing to show yet.");
		}else {
			request.setAttribute("dailyList", dailyList);
		}
		if(weeklyItem==null || weeklyItem.isEmpty()) {
			request.setAttribute("weeklyItemMsg", "There is no top three items for this week yet.");
		}else {
			request.setAttribute("weeklyItemList", weeklyItem);
		}
		if(monthlyItem==null || monthlyItem.isEmpty()) {
			request.setAttribute("monthlyItemMsg", "There is no top three items for this month yet.");
		}else {
			request.setAttribute("monthlyItemList", monthlyItem);
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
