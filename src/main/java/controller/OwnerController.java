package controller;

import java.util.*;
import model.*;
import dao.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@WebServlet("/OwnerController")
@MultipartConfig
public class OwnerController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String password,ownerName;
	
	//objects
	Restaurant_Owner resO=new Restaurant_Owner();
	OwnerDAO dao=new OwnerDAO();
	OwnerDAO2 dao2=new OwnerDAO2();
	List<Voucher> orderList=new ArrayList<Voucher>();
	
	RequestDispatcher dis=null;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
	    
		try {
			getRestaurantName(request,response);
		} catch (ClassNotFoundException | SQLException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		request.setAttribute("RestaurantName", resO.getRestaurant_name());
		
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
			} catch (ClassNotFoundException | SQLException | ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "confirm":{
			try {
				orderConfirm(request,response);
			} catch (ClassNotFoundException | SQLException | ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		case "newItems":{
			try {
				addNewItems(request,response);
			} catch (ClassNotFoundException | IOException | ServletException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "itemEdit":{
			try {
				editProcess(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "itemDelete":{
			try {
				deleteProcess(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		case "promotions":{
			try {
				addPromotions(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "promotionEdit":{
			try {
				editPromotions(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "promotionDelete":{
			try {
				deletePromotions(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "sendBookingNoti":{
			try {
				changeBookingsState(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "delieveredOrders":{
			try {
				endOrder(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "celebrateBooking":{
			try {
				endBooking(request,response);
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		};break;
		case "sendMsg":{
			try {
				sendMsg(request,response);
			} catch (ClassNotFoundException | SQLException | ServletException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		}
	}
	
	public void getRestaurantName(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		response.setContentType("text/html");
	    HttpSession session=request.getSession();
	    password= (String) session.getAttribute("ownerpassword");
	    ownerName= (String)session.getAttribute("ownerName");
		resO=OwnerDAO.getRestaurantName(ownerName, password);
		System.out.println("Successfully get owner and restaurnat objects.");
	}
	
	public void doFast(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		
		System.out.println("Starting doFast.");
		getOrders(request,response);
		getBookings(request,response);
		displayProcessingOrders(request,response);
		displayProcessingBookings(request,response);
		displayItems(request,response);
		getFeedbacks(request,response);
		displayPromotions(request,response);
		getSalesOverview(request,response);
		displayMyOrders(request,response);
		displayBookings(request,response);
		displayMyMsg(request,response);
		dis = request.getRequestDispatcher("ownerIndex.jsp");
		dis.forward(request, response);
	}

	public void getOrders(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		
		System.out.println("Starting orders.");
		List<Voucher> pendingOrder=new ArrayList<>();
		pendingOrder=OwnerDAO.getOrders(resO.getRestaurant_id());
		System.out.println(orderList.size());
		if(pendingOrder.size()==0) {
			request.setAttribute("orderMsg", "There is no update order here.");
		}else {
		pendingOrder.forEach(voucher->{
			System.out.println("Name: "+voucher.getCustomer_Name());
			List<Item> items=voucher.getItems();
			items.forEach(item->{
				System.out.println("Items:"+item.getItem_Name());
			});
		});
		System.out.print("Order pending count:"+pendingOrder.size());
		request.setAttribute("PendingOrders", pendingOrder);
		}
	}
	
	public void orderConfirm(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		System.out.println("OrderConfirm process starts.");
		int voucher_id=Integer.parseInt(request.getParameter("voucher_id"));
		OwnerDAO.orderConfirm(voucher_id,resO.getRestaurant_id());
		doFast(request,response);
		System.out.println("Order Confirm mission completed.");
	}
	
	public void displayMyOrders(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Voucher> myOrder =new ArrayList<>();
		myOrder=OwnerDAO.getMyOrder(resO.getRestaurant_id());
		request.setAttribute("myOrderLists", myOrder);
	}
	
	public void displayProcessingBookings(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Bookings> processBlist=new ArrayList<>();
		processBlist=OwnerDAO.displayProcessBooking(resO.getRestaurant_id());
		if(processBlist==null || processBlist.isEmpty()) {
			request.setAttribute("processingBookingMsg", "There is no party to celebrate.");
		}else {
			request.setAttribute("processingBookingList", processBlist);
		}
	}


	public void displayProcessingOrders(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Voucher> processVlist=new ArrayList<>();
		processVlist=OwnerDAO.displayProcessingOrders(resO.getRestaurant_id());
		if(processVlist==null || processVlist.isEmpty()) {
			request.setAttribute("processingOrderMsg", "There is no order to deliver.");
		}else {
			request.setAttribute("processingOrderList", processVlist);
		}
	}

	
	public void addNewItems(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException, ClassNotFoundException, SQLException {
        System.out.println("Adding new Menu started.");

        InputStream fileContent = null;
        Item item = new Item();

        item.setItem_Name(request.getParameter("itemName"));

        Part filePart = request.getPart("image");
        if (filePart != null) {
            fileContent = filePart.getInputStream();
            item.setFile(fileContent);
        }

        String price = request.getParameter("itemPrice");
        item.setPrice(Integer.parseInt(price));
        item.setRestaurant_id(resO.getRestaurant_id());
        item.setCategory(request.getParameter("category"));
        OwnerDAO.saveNewItem(item);

        System.out.println("Successfully saved new Item.");
        doFast(request,response);
    }
	
	public void displayItems(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		System.out.println("DisplayItems is started.");
		List<Item> itemsList=new ArrayList<>();
		itemsList=OwnerDAO.displayItems(resO.getRestaurant_id());
		
		List<Item> breakfast=new ArrayList<>();
		List<Item> lunch=new ArrayList<>();
		List<Item> snack=new ArrayList<>();
		List<Item> drink=new ArrayList<>();
		
		if(itemsList==null || itemsList.isEmpty()) {
			request.setAttribute("itemsMsg", "There is no Menus. Please add new Menus and get start your business.");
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
	
	public void editProcess(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");
		System.out.println("editItem stated.");
		Item item=new Item();
		item.setItem_Id(Integer.parseInt(request.getParameter("item_Id")));
		item.setRestaurant_id(Integer.parseInt(request.getParameter("res_id")));
		item.setItem_Name(request.getParameter("item_Name"));
		item.setPrice(Integer.parseInt(request.getParameter("price")));
		item.setCategory(request.getParameter("category"));
		OwnerDAO.editItem(item);
		doFast(request,response);
	}
	
	public void deleteProcess(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		int item_id=Integer.parseInt(request.getParameter("item_Id"));
		int res_id=Integer.parseInt(request.getParameter("res_id"));
		OwnerDAO.deleteItem(item_id,res_id);
		doFast(request,response);
	}
	
	public void getBookings(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Booking display started.");
		List<Bookings> bookingList=new ArrayList<>();
		bookingList=OwnerDAO.getBookings(resO.getRestaurant_id());
		if (bookingList == null || bookingList.isEmpty()) {
		    System.out.println("Booking list is null or empty");
		    request.setAttribute("bookingMsg", "There is no bookings to check.");
		} else {
		    System.out.println("Booking list has entries: " + bookingList.size());
		    request.setAttribute("bookingsList", bookingList);
		}

	}
	
	//this method save the back_description into BookingNoti table and will change the confirm attribute of Bookin_voucher table to process
	public void changeBookingsState(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		System.out.println("Change Booking State starts.");
		BookingNoti noti=new BookingNoti();
		noti.setBooking_voucher_id(Integer.parseInt(request.getParameter("book_id")));
		noti.setMember_id(Integer.parseInt(request.getParameter("member_id")));
		noti.setBack_description(request.getParameter("back_description"));
		noti.setRes_id(resO.getRestaurant_id());
		String money=request.getParameter("actual_money");
		if (money != null && !money.isEmpty()) {
		    noti.setActual_money(Integer.parseInt(money));
		} else {
		   noti.setActual_money(Integer.parseInt(request.getParameter("predict")));
		}
		OwnerDAO.changeBookingState(noti);
		doFast(request,response);
		System.out.println("Successfully change process state and saved BookingNoti.");
	}
	
	
	public void displayBookings(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		System.out.println("Display Completed Booking started.");
		List<Bookings> bookingList=new ArrayList<>();
		bookingList=OwnerDAO.displayCompletedBooking(resO.getRestaurant_id());
		if (bookingList == null || bookingList.isEmpty()) {
		    System.out.println("Booking list is null or empty");
		    request.setAttribute("CompleteBookingMsg", "There is no bookings to check.");
		} else {
		    System.out.println("Booking list has entries: " + bookingList.size());
		    request.setAttribute("completedBookingList", bookingList);
		}
	}
	
	public void endBooking(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		System.out.println("End Booking Started.");
		int bv_id=Integer.parseInt(request.getParameter("booking_voucher_id"));
		OwnerDAO.endBooking(bv_id,resO.getRestaurant_id());
		doFast(request,response);
	}

	public void endOrder(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		System.out.println("End Order started.");
		int v_id=Integer.parseInt(request.getParameter("voucher_id"));
		OwnerDAO.endOrder(v_id,resO.getRestaurant_id());
		doFast(request,response);
	}
	
	public void getFeedbacks(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Feedback> feedList=new ArrayList<>();
		feedList=OwnerDAO.displayFeedback(resO.getRestaurant_id());
		if(feedList==null || feedList.isEmpty()) {
			request.setAttribute("feedbackMsg", "There is no review for your restaurant.");
		}else {
			request.setAttribute("feedbackList", feedList);
		}
	}
	
	public void getSalesOverview(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Sales> annualList=new ArrayList<>();
		List<Sales> monthlyList=new ArrayList<>();
		List<Sales> weeklyList=new ArrayList<>();
		List<Sales> dailyList=new ArrayList<>();
		List<SalesItem> weeklyItem=new ArrayList<>();
		List<SalesItem> monthlyItem=new ArrayList<>();
		annualList=OwnerDAO.getAnnualSales(resO.getRestaurant_id());
		monthlyList=OwnerDAO.getMonthlySales(resO.getRestaurant_id());
		weeklyList=OwnerDAO.getWeeklySales(resO.getRestaurant_id());
		dailyList=OwnerDAO.getDailySales(resO.getRestaurant_id());
		weeklyItem=OwnerDAO.getWeeklyItem(resO.getRestaurant_id());
		monthlyItem=OwnerDAO.getMonthlyItem(resO.getRestaurant_id());
		request.setAttribute("annualList", annualList);
		request.setAttribute("monthlyList", monthlyList);
		request.setAttribute("weeklyList", weeklyList);
		request.setAttribute("dailyList", dailyList);
		request.setAttribute("weeklyItemList", weeklyItem);
		request.setAttribute("monthlyItemList", monthlyItem);
	}
	
	public void displayPromotions(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Promotions> promoList=new ArrayList<>();
		promoList=OwnerDAO.displayPromotions(resO.getRestaurant_id());
		if(promoList==null || promoList.isEmpty()) {
			request.setAttribute("promotionMsg", "There is no promotion from your restaurant.So add now new promotion.");
		}else {
			request.setAttribute("promotionList", promoList);
			System.out.println("Successfully display promotion Lists.");
		}
	}
	
	public void addPromotions(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		System.out.println("AddPromotion function started.");
		Promotions promotion=new Promotions();
		promotion.setRes_id(resO.getRestaurant_id());
		promotion.setPromotion_header(request.getParameter("p_header"));
		promotion.setPromotion_detail(request.getParameter("p_detail"));
		promotion.setDue_date(request.getParameter("due_date"));
		OwnerDAO.addNewPromotion(promotion);
		doFast(request,response);
	}
	
	public void editPromotions(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		Promotions promotion=new Promotions();
		promotion.setPromotion_id(Integer.parseInt(request.getParameter("promotion_id")));
		promotion.setRes_id(Integer.parseInt(request.getParameter("res_id")));
		promotion.setPromotion_header(request.getParameter("p_header"));
		promotion.setPromotion_detail(request.getParameter("p_detail"));
		promotion.setDue_date(request.getParameter("due_date"));
		OwnerDAO.editPromotion(promotion);
		doFast(request,response);
	}
	
	public void deletePromotions(HttpServletRequest request,HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		Promotions promotion=new Promotions();
		promotion.setPromotion_id(Integer.parseInt(request.getParameter("promotion_id")));
		promotion.setRes_id(Integer.parseInt(request.getParameter("res_id")));
		promotion.setPromotion_header(request.getParameter("p_header"));
		promotion.setPromotion_detail(request.getParameter("p_detail"));
		promotion.setDue_date(request.getParameter("due_date"));
		OwnerDAO.deletePromotion(promotion);
		doFast(request,response);
	}
	
	public void sendMsg(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException, ServletException, IOException {
		Message msg=new Message();
		msg.setMsg(request.getParameter("msg"));
		msg.setOwner_id(resO.getOwner_id());
		msg.setPhone_number(resO.getPhone_number());
		OwnerDAO.saveMsg(msg);
		doFast(request,response);
	}
	
	public void displayMyMsg(HttpServletRequest request, HttpServletResponse response) throws ClassNotFoundException, SQLException {
		List<Message> msgList=new ArrayList<>();
		msgList=OwnerDAO.getMyMsg(resO.getOwner_id());
		request.setAttribute("msgList", msgList);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
