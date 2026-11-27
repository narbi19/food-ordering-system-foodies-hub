package dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.*;
import util.*;

public class AdminDAO {
	public static Connection con = null;
	public static PreparedStatement pre = null;
	public static Statement sta = null;
	public static ResultSet set = null;

	public static List<Website> getWebsiteInfo() throws ClassNotFoundException, SQLException {
		List<Website> webList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from website;";
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Website website=new Website();
			website.setWebsite_name(set.getString("website_name"));
			website.setOwner_name(set.getString("owner_name"));
			website.setRestaurant_count(set.getInt("restaurant_count"));
			website.setMember_count(set.getInt("user_count"));
			webList.add(website);
		}
		return webList;
	}

	public static List<Developer> getDevelopers() throws ClassNotFoundException, SQLException {
		List<Developer> devList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from developers";
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Developer dev=new Developer();
			dev.setDeveloper_name(set.getString("developer_name"));
			dev.setRole(set.getString("role"));
			dev.setTelegram(set.getString("telegram"));
			dev.setPhone_number(set.getLong("phone_number"));
			devList.add(dev);
		}
		return devList;
	}

	public static void addNewRestaurant(Restaurant_Owner res_O) throws ClassNotFoundException, SQLException, IOException {
		con=DBConnection.openConnection();
		int owner_id = 0;
		String sql1="insert into owner (owner_name,phone_number,mail,password) values (?,?,?,?)";
		//adding new owner
		pre=con.prepareStatement(sql1);
		pre.setString(1, res_O.getOwner_name());
		pre.setLong(2, res_O.getPhone_number());
		pre.setString(3, res_O.getOwner_mail());
		pre.setString(4, res_O.getOwner_password());
		pre.executeUpdate();
		
		//select the owner id
		String str="select owner_id from owner where owner_name=? and password=?";
		pre=con.prepareStatement(str);
		pre.setString(1, res_O.getOwner_name());
		pre.setString(2, res_O.getOwner_password());
		set=pre.executeQuery();
		while(set.next()) {
			owner_id=set.getInt("owner_id");
		}
		System.out.println("Owner_id:"+owner_id);
		
		//add new restaurant
		String sql2="insert into restaurant (restaurant_name, owner_id, restaurant_photo, operating_hour,phone_number) values (?,?,?,?,?)";
		try(InputStream filecontent=res_O.getRestaurant_photo()){
			pre=con.prepareStatement(sql2);
			pre.setString(1, res_O.getRestaurant_name());
			pre.setInt(2, owner_id);
			pre.setBinaryStream(3, filecontent);
			pre.setString(4,res_O.getOperating_hour());
			pre.setLong(5,res_O.getRes_phone());
			pre.executeUpdate();
			System.out.println("Successfully saved new restaurant in Database");
		}finally {
			if(pre!=null)pre.close();
			if(con!=null)con.close();
		}
		addRestaurantCount();
	}
	
	public static void addRestaurantCount() throws ClassNotFoundException, SQLException {
		con=DBConnection.openConnection();
		String sql="UPDATE website SET restaurant_count = restaurant_count + 1 WHERE website_id=1;";
		pre=con.prepareStatement(sql);
		pre.executeUpdate();
		System.out.println("Update restaurant count;");
	}

	public static List<Restaurant_Owner> getRestaurants() throws ClassNotFoundException, SQLException {
		System.out.println("Get Res DAO");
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
			System.out.println(res.getOperating_hour());
			res.setRes_phone(set.getLong("phone_number"));	
			System.out.println(res.getRes_phone());
			resList.add(res);
		}
		return resList;
	}

	public static Restaurant_Owner getRestaurantInfo(int res_id) throws ClassNotFoundException, SQLException {
		Restaurant_Owner resO=new Restaurant_Owner();
		con=DBConnection.openConnection();
		String sql1="select* from restaurant where restaurant_id="+res_id;
		sta=con.createStatement();
		set=sta.executeQuery(sql1);
		while(set.next()) {
			resO.setOwner_id(set.getInt("owner_id"));
			resO.setRestaurant_id(res_id);
			resO.setRestaurant_name(set.getString("restaurant_name"));
			resO.setOperating_hour(set.getString("operating_hour"));
			System.out.println("Owner-id:"+resO.getOwner_id());
			String sql2="select* from owner where owner_id="+resO.getOwner_id();
			sta=con.createStatement();
			set=sta.executeQuery(sql2);
			while(set.next()) {
				resO.setOwner_name(set.getString("owner_name"));
				resO.setPhone_number(set.getLong("phone_number"));
				resO.setOwner_mail(set.getString("mail"));
			}
		}
		
		System.out.println("Successfully get owner Information and restaurant informatio.");
		return resO;
	}

	public static List<Item> displayMenu(int restaurant_id) throws ClassNotFoundException, SQLException {
		System.out.println("Restaurant_id(menu):"+restaurant_id);
		List<Item> menuList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from items where restaurant_id="+restaurant_id;
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Item menu=new Item();
			menu.setItem_Id(set.getInt("items_id"));
			menu.setItem_Name(set.getString("items_name"));
			menu.setPrice(set.getInt("items_price"));
			menu.setCategory(set.getString("category"));
			menu.setRestaurant_id(set.getInt("restaurant_id"));
			menuList.add(menu);
		}
		return menuList;
	}

	public static List<Voucher> displayOrder(int restaurant_id) throws ClassNotFoundException, SQLException {
		System.out.println("Restaurant_id(order)"+restaurant_id);
		List<Voucher> orderList=new ArrayList<>();
		int currentVoucherId=-1;
		Voucher voucher=null;
		List<Item> itemList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql = "SELECT voucher.*, items.items_name AS item_name, voucher_items.quantity AS quantity, voucher_items.sum_price AS price " +
	             "FROM voucher " +
	             "LEFT JOIN voucher_items ON voucher.voucher_id = voucher_items.voucher_id " +
	             "LEFT JOIN items ON voucher_items.items_id = items.items_id " +
	             "WHERE voucher.restaurant_id = ? AND voucher.confirm = 'completed';";
		
		pre = con.prepareStatement(sql);
	    pre.setInt(1, restaurant_id);
	    set = pre.executeQuery();
	    
	    while (set.next()) {
	        int voucherId = set.getInt("voucher_id");
	        if (voucherId != currentVoucherId) {
	            if (voucher != null) {
	                voucher.setItems(itemList);
	                orderList.add(voucher);
	            }

	            voucher = new Voucher();
	            itemList = new ArrayList<>();

	            voucher.setVoucher_id(voucherId);
	            if (set.getString("member_name") != null) {
	                voucher.setCustomer_Name(set.getString("member_name"));
	                System.out.println(set.getString("member_name"));
	            } else if (set.getString("guest_name") != null) {
	                voucher.setCustomer_Name(set.getString("guest_name"));
	            } 
	            voucher.setLocation(set.getString("location"));
	            voucher.setPhoneNo(set.getString("phoneNumber"));
	            voucher.setDate(set.getDate("date"));
	            voucher.setTotalPrice(set.getInt("total_price"));
	            
	            currentVoucherId = voucherId;
	        }

	        // Add items to itemList
	        Item items = new Item();
	        items.setItem_Name(set.getString("item_name"));
	        items.setQuantity(set.getInt("quantity"));
	        items.setPrice(set.getInt("price"));
	        itemList.add(items);
	    }
	    
	    if (voucher != null) {
	        voucher.setItems(itemList);
	        orderList.add(voucher);
	    }
	    
	    return orderList;
	}

	public static List<Bookings> displayBooking(int restaurant_id) throws ClassNotFoundException, SQLException {
		con=DBConnection.openConnection();
		List<Integer> ids=new ArrayList<Integer>();
		List<Bookings> bookingList=new ArrayList<>();
	
		String sql1="select booking_voucher_id from booking_voucher where restaurant_id="+restaurant_id+" and confirm='completed'";
		set=sta.executeQuery(sql1);
		while(set.next()) {
			System.out.println("First voucher_id"+set.getInt("booking_voucher_id"));
			ids.add(set.getInt("booking_voucher_id"));
		}
		
		for(int j=0;j<ids.size();j++) {
			List<Item> itemList=new ArrayList<>();
			Bookings book=new Bookings();
			
			String sql2="SELECT booking_voucher.*, booking_items.book_items_name AS item_name, booking_voucher_items.quantity AS quantity, booking_voucher_items.sum_price AS price FROM booking_voucher LEFT JOIN booking_voucher_items ON booking_voucher.booking_voucher_id=booking_voucher_items.booking_voucher_id "
					+ "LEFT JOIN booking_items ON booking_voucher_items.booking_items_id = booking_items.booking_items_id "
					+ "Where booking_voucher.booking_voucher_id=?";
			pre = con.prepareStatement(sql2);
			pre.setInt(1, ids.get(j));
	        set = pre.executeQuery();
		
	        while(set.next()) {
	        	book.setBook_id(set.getInt("booking_voucher_id"));
	        	book.setFull_name(set.getString("full_name"));
	        	book.setMember_id(set.getInt("member_id"));
	        	book.setPhone_number(set.getLong("phoneNumber"));
	        	book.setCelebrate_date(set.getString("celebrate_date"));
	        	book.setDescription(set.getString("description"));
	        	book.setPredict_money(set.getInt("predict_amount"));
	        	book.setActual_money(set.getInt("actual_amount"));
	        	
	        	//adding item
	        	Item items = new Item();
                items.setItem_Name(set.getString("item_name"));
                items.setQuantity(set.getInt("quantity"));
                items.setPrice(set.getInt("price"));
                itemList.add(items);
	        }
	        book.setItems(itemList);
	        bookingList.add(book);
        }
		System.out.println("Successfully return complete bookingList.");
		return bookingList;
	}

	public static List<Feedback> displayFeedback(int restaurant_id) {
		// TODO Auto-generated method stub
		return null;
	}

	public static List<Promotions> displayPromotions(int restaurant_id) {
		// TODO Auto-generated method stub
		return null;
	}

	public static List<Sales> getAnnualSales(int restaurant_id) throws SQLException, ClassNotFoundException {
		System.out.println("AnnualSales database started.");
		con=DBConnection.openConnection();
		List<Sales> annual=new ArrayList<>();
		String sql="SELECT\r\n"
				+ "    YEAR(date) AS sale_year,\r\n"
				+ "    SUM(total_price) AS total_sales\r\n"
				+ "FROM (\r\n"
				+ "    SELECT date, total_price, restaurant_id FROM voucher\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT date, actual_amount AS total_price, restaurant_id FROM booking_voucher\r\n"
				+ ") AS combined\r\n"
				+ "WHERE restaurant_id = ?\r\n"
				+ "GROUP BY YEAR(date)\r\n"
				+ "ORDER BY YEAR(date) DESC;\r\n"
				+ "";
		pre=con.prepareStatement(sql);
		pre.setInt(1, restaurant_id);
		set=pre.executeQuery();
		while(set.next()) {
			Sales sale=new Sales();
			sale.setYear(set.getInt("sale_year"));
			sale.setTotal_sales(set.getInt("total_sales"));
			annual.add(sale);
		}
		return annual;
	}

	public static List<Sales> getMonthlySales(int restaurant_id) throws ClassNotFoundException, SQLException {
		System.out.println("MonthlySales database started.");
		con=DBConnection.openConnection();
		List<Sales> monthly=new ArrayList<>();
		String sql="SELECT\r\n"
				+ "    YEAR(date) AS year,\r\n"
				+ "    MONTH(date) AS month,\r\n"
				+ "    SUM(total_price) AS total_sales\r\n"
				+ "FROM (\r\n"
				+ "    SELECT date, total_price, restaurant_id FROM voucher\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT date, actual_amount AS total_price, restaurant_id FROM booking_voucher\r\n"
				+ ") AS combined\r\n"
				+ "WHERE restaurant_id = ?\r\n"
				+ "GROUP BY YEAR(date), MONTH(date)\r\n"
				+ "ORDER BY YEAR(date) DESC, MONTH(date) DESC;\r\n"
				+ "";
		pre=con.prepareStatement(sql);
		pre.setInt(1, restaurant_id);
		set=pre.executeQuery();
		while(set.next()) {
			Sales sale=new Sales();
			sale.setYear(set.getInt("year"));
			sale.setMonth(set.getInt("month"));
			sale.setTotal_sales(set.getInt("total_sales"));
			monthly.add(sale);
		}
		return monthly;
	}

	public static List<Sales> getWeeklySales(int restaurant_id) throws ClassNotFoundException, SQLException {
		System.out.println("WeeklySales database started.");
		con=DBConnection.openConnection();
		List<Sales> weekly=new ArrayList<>();
		String sql="SELECT\r\n"
				+ "    YEAR(date) AS year,\r\n"
				+ "    MONTH(date) AS month,\r\n"
				+ "    WEEK(date, 1) AS week, -- The 1 in WEEK function is for ISO week numbering\r\n"
				+ "    SUM(total_price) AS total_sales\r\n"
				+ "FROM (\r\n"
				+ "    SELECT date, total_price, restaurant_id FROM voucher\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT date, actual_amount AS total_price, restaurant_id FROM booking_voucher\r\n"
				+ ") AS combined\r\n"
				+ "WHERE restaurant_id = ?\r\n"
				+ "GROUP BY YEAR(date), MONTH(date), WEEK(date, 1)\r\n"
				+ "ORDER BY YEAR(date) DESC, MONTH(date) DESC, WEEK(date, 1) DESC;\r\n"
				+ "";
		pre=con.prepareStatement(sql);
		pre.setInt(1, restaurant_id);
		set=pre.executeQuery();
		while(set.next()) {
			Sales sale=new Sales();
			sale.setYear(set.getInt("year"));
			sale.setMonth(set.getInt("month"));
			sale.setWeek(set.getInt("week"));
			sale.setTotal_sales(set.getInt("total_sales"));
			weekly.add(sale);
		}
		return weekly;
	}

	public static List<Sales> getDailySales(int restaurant_id) throws ClassNotFoundException, SQLException {
		System.out.println("DailySales database started.");
		List<Sales> day=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="SELECT\r\n"
				+ "    YEAR(date) AS year,\r\n"
				+ "    MONTH(date) AS month,\r\n"
				+ "    WEEK(date, 1) AS week,\r\n"
				+ "    DATE(date) AS day,\r\n"
				+ "    SUM(total_price) AS total_sales\r\n"
				+ "FROM (\r\n"
				+ "    SELECT date, total_price, restaurant_id FROM voucher\r\n"
				+ "    UNION ALL\r\n"
				+ "    SELECT date, actual_amount AS total_price, restaurant_id FROM booking_voucher\r\n"
				+ ") AS combined\r\n"
				+ "WHERE restaurant_id = ?\r\n"
				+ "GROUP BY YEAR(date), MONTH(date), WEEK(date, 1), DATE(date)\r\n"
				+ "ORDER BY YEAR(date) DESC, MONTH(date) DESC, WEEK(date,1) DESC, DATE(date) DESC;\r\n"
				+ "";
		pre=con.prepareStatement(sql);
		pre.setInt(1, restaurant_id);
		set=pre.executeQuery();
		while(set.next()) {
			Sales sale=new Sales();
			sale.setYear(set.getInt("year"));
			sale.setMonth(set.getInt("month"));
			sale.setWeek(set.getInt("week"));
			sale.setDay(set.getDate("day"));
			sale.setTotal_sales(set.getInt("total_sales"));
			day.add(sale);
		}
		return day;
	}
	
	public static List<SalesItem> getWeeklyItem(int restaurant_id) throws ClassNotFoundException, SQLException {
		List<SalesItem> sales=new ArrayList<>();
		String sql = null;
		String item_name=null;
		con=DBConnection.openConnection();
		sql = "WITH WeeklySales AS (\r\n"
			    + "    SELECT \r\n"
			    + "        i.items_name,\r\n"
			    + "        MONTHNAME(v.date) AS month_name, "
			    + "        YEAR(v.date) AS year,\r\n"
			    + "        WEEK(v.date, 1) AS week_number, "
			    + "        DATE_FORMAT(MIN(v.date), '%W, %e, %Y') AS week_start_date, -- Format the start date of the week\r\n"
			    + "        DATE_FORMAT(MAX(v.date), '%W, %e, %Y') AS week_end_date,   -- Format the end date of the week\r\n"
			    + "        SUM(vi.quantity) AS total_quantity_sold,\r\n"
			    + "        SUM(vi.sum_price) AS total_sales\r\n"
			    + "    FROM \r\n"
			    + "        voucher_items vi\r\n"
			    + "    JOIN \r\n"
			    + "        items i ON vi.items_id = i.items_id\r\n"
			    + "    JOIN \r\n"
			    + "        voucher v ON vi.voucher_id = v.voucher_id\r\n"
			    + "    WHERE \r\n"
			    + " 	 v.restaurant_id=?"
			    + "      AND  YEAR(v.date) = YEAR(CURDATE()) \r\n"
			    + "      AND WEEK(v.date, 1) = WEEK(CURDATE(), 1) "
			    + "    GROUP BY \r\n"
			    + "        i.items_name, month_name, year, week_number\r\n"
			    + ")\r\n"
			    + "SELECT \r\n"
			    + "    items_name,\r\n"
			    + "    month_name,\r\n"
			    + "    week_start_date,\r\n"
			    + "    week_end_date,\r\n"
			    + "    total_quantity_sold,\r\n"
			    + "    total_sales\r\n"
			    + "FROM \r\n"
			    + "    WeeklySales\r\n"
			    + "ORDER BY \r\n"
			    + "    total_quantity_sold DESC\r\n"
			    + "LIMIT 3;";

		pre=con.prepareStatement(sql);
		pre.setInt(1, restaurant_id);
		set=pre.executeQuery();
		while(set.next()) {
			SalesItem item=new SalesItem();
			item.setName(set.getString(item_name));
			item.setMonth(set.getString("month_name"));
			item.setStartDate(set.getString("week_start_date"));
			item.setEndDate(set.getString("week_end_date"));
			item.setQuantity(set.getInt("total_quantity_sold"));
			item.setSales(set.getInt("total_sales"));
			sales.add(item);
		}
		return sales;
	}

	public static List<SalesItem> getMonthlyItem(int restaurant_id) throws ClassNotFoundException, SQLException {
		List<SalesItem> sales=new ArrayList<>();
		String sql = null;
		String item_name=null;
		con=DBConnection.openConnection();
		sql = "WITH MonthlySales AS (\r\n"
			    + "    SELECT \r\n"
			    + "        i.items_name,\r\n"
			    + "        MONTHNAME(v.date) AS month_name, -- Get the month name\r\n"
			    + "        YEAR(v.date) AS year,\r\n"
			    + "        SUM(vi.quantity) AS total_quantity_sold,\r\n"
			    + "        SUM(vi.sum_price) AS total_sales\r\n"
			    + "    FROM \r\n"
			    + "        voucher_items vi\r\n"
			    + "    JOIN \r\n"
			    + "        items i ON vi.items_id = i.items_id\r\n"
			    + "    JOIN \r\n"
			    + "        voucher v ON vi.voucher_id = v.voucher_id\r\n"
			    + "    WHERE \r\n"
			    + "        v.restaurant_id = ? -- Filter for the specific restaurant\r\n"
			    + "        AND YEAR(v.date) = YEAR(CURDATE()) \r\n"
			    + "        AND MONTH(v.date) = MONTH(CURDATE()) -- Filter for the current month\r\n"
			    + "    GROUP BY \r\n"
			    + "        i.items_name, month_name, year\r\n"
			    + ")\r\n"
			    + "SELECT \r\n"
			    + "    items_name,\r\n"
			    + "    month_name,\r\n"
			    + "    total_quantity_sold,\r\n"
			    + "    total_sales\r\n"
			    + "FROM \r\n"
			    + "    MonthlySales\r\n"
			    + "ORDER BY \r\n"
			    + "    total_quantity_sold DESC\r\n"
			    + "LIMIT 3;"; 
		pre=con.prepareStatement(sql);
		pre.setInt(1, restaurant_id);
		set=pre.executeQuery();
		while(set.next()) {
			SalesItem item=new SalesItem();
			item.setName(set.getString(item_name));
			item.setMonth(set.getString("month_name"));
			item.setQuantity(set.getInt("total_quantity_sold"));
			item.setSales(set.getInt("total_sales"));
			sales.add(item);
		}
		return sales;
	}

	public static List<Member> getMembers() throws ClassNotFoundException, SQLException {
		List<Member> memberList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from member;";
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Member member=new Member();
			member.setMember_id(set.getInt("member_id"));
			member.setMember_name(set.getString("member_name"));
			member.setPhone_number(set.getLong("phone_number"));
			member.setUcsy_mail(set.getString("ucsy_mail"));
			memberList.add(member);
		}
		return memberList;
	}

	public static List<Ads> getads() throws ClassNotFoundException, SQLException {
		List<Ads> adsList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from ads;";
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Ads ads=new Ads();
			ads.setAds_id(set.getInt("ads_id"));
			ads.setAds_header(set.getString("ads_header"));
			ads.setAds_body(set.getString("ads_body"));
			ads.setAds_profit(set.getInt("ads_profit"));
			ads.setDate(set.getDate("date"));
			ads.setDue_date(set.getString("due_date"));
			adsList.add(ads);
		}
		return adsList;
	}

	public static void addNewAds(Ads ads) throws ClassNotFoundException, SQLException, IOException {
		con=DBConnection.openConnection();
		String sql="insert into ads (ads_header,ads_body,ads_photo,ads_profit,due_date) values (?,?,?,?,?);";
		pre=con.prepareStatement(sql);
		try(InputStream filecontent=ads.getAds_photo()){
			pre.setString(1,ads.getAds_header());
			pre.setString(2, ads.getAds_body());
			pre.setBinaryStream(3, ads.getAds_photo());
			pre.setInt(4, ads.getAds_profit());
			pre.setString(5, ads.getDue_date());
			pre.executeUpdate();
		}finally {
			if(pre!=null)pre.close();
			if(con!=null)con.close();
		}
		
	}

	public static List<Message> getMsg() throws ClassNotFoundException, SQLException {
		List<Message> msgList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from message;";
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Message msg=new Message();
			msg.setMsg_id(set.getInt("message_id"));
			msg.setMsg(set.getString("message"));
			msg.setPhone_number(set.getLong("phone_number"));
			msgList.add(msg);
		}
		return msgList;
	}

	public static Profit getProfit() throws SQLException, ClassNotFoundException {
		con=DBConnection.openConnection();
		Profit profit=new Profit();
		int count = 0,amount = 0;
		String str="select ads_profit from ads;";
		sta=con.createStatement();
		set=sta.executeQuery(str);
		while(set.next()) {
			count=+1;
			amount+=set.getInt("ads_profit");
		}
		profit.setAdsCount(count);
		profit.setProfitAmount(amount);
		return profit;
	}

}
