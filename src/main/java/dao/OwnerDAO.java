package dao;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.*;
import util.DBConnection;

public class OwnerDAO {
	public static Connection con = null;
	public static PreparedStatement pre = null;
	public static Statement sta = null;
	public static ResultSet set = null;
	static List<Integer> voucher_ids=null;
	
	public static Restaurant_Owner getRestaurantName(String ownerName,String ownerPassword) throws ClassNotFoundException, SQLException {
		Restaurant_Owner resO=new Restaurant_Owner();
		String sql1="select* from owner";
		con = DBConnection.openConnection();
		sta=con.createStatement();
		set=sta.executeQuery(sql1);
		while(set.next()) {
			if(ownerName.equals(set.getString("owner_name")) && ownerPassword.equals(set.getString("password"))) {
			resO.setOwner_id(set.getInt("owner_id"));
			resO.setOwner_mail(set.getString("mail"));
			resO.setOwner_name(set.getString("owner_name"));
			resO.setOwner_password(set.getString("password"));
			}
		}
		Statement sta2=con.createStatement();
		ResultSet set=sta2.executeQuery("select* from restaurant where owner_id="+resO.getOwner_id());
		while(set.next()) {
			resO.setRestaurant_id(set.getInt("restaurant_id"));
			resO.setRestaurant_name(set.getString("restaurant_name"));
		}
		System.out.println(resO.getOwner_id());
		System.out.println(resO.getOwner_mail());
		System.out.println(resO.getOwner_name());
		System.out.println(resO.getRestaurant_id());
		System.out.println(resO.getRestaurant_name());
		return resO;
	}
	
	public static List<Voucher> getOrders(int res_id) throws SQLException, ClassNotFoundException {
		List<Voucher> orderList=new ArrayList<>();
		int currentVoucherId=-1;
		Voucher voucher=null;
		List<Item> itemList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql = "SELECT voucher.*, items.items_name AS item_name, voucher_items.quantity AS quantity, voucher_items.sum_price AS price " +
	             "FROM voucher " +
	             "LEFT JOIN voucher_items ON voucher.voucher_id = voucher_items.voucher_id " +
	             "LEFT JOIN items ON voucher_items.items_id = items.items_id " +
	             "WHERE voucher.restaurant_id = ? AND voucher.confirm = 'pending';";
		
		pre = con.prepareStatement(sql);
	    pre.setInt(1, res_id);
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

	public static void orderConfirm(int voucher_id,int res_id) throws SQLException, ClassNotFoundException {
		con=DBConnection.openConnection();
		String sql="update voucher set confirm=? where voucher_id=?";
		pre=con.prepareStatement(sql);
		pre.setString(1, "confirmed");
		pre.setInt(2,voucher_id);
		pre.executeUpdate();
		System.out.println("Successfully confirm the order.");
	}
	
	public static List<Voucher> getMyOrder(int res_id) throws ClassNotFoundException, SQLException{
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
	    pre.setInt(1, res_id);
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
	
	public static List<Voucher> displayProcessingOrders(int res_id) throws ClassNotFoundException, SQLException{
		List<Voucher> orderList=new ArrayList<>();
		int currentVoucherId=-1;
		Voucher voucher=null;
		List<Item> itemList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql = "SELECT voucher.*, items.items_name AS item_name, voucher_items.quantity AS quantity, voucher_items.sum_price AS price " +
	             "FROM voucher " +
	             "LEFT JOIN voucher_items ON voucher.voucher_id = voucher_items.voucher_id " +
	             "LEFT JOIN items ON voucher_items.items_id = items.items_id " +
	             "WHERE voucher.restaurant_id = ? AND voucher.confirm = 'confirmed';";
		
		pre = con.prepareStatement(sql);
	    pre.setInt(1, res_id);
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
	
	public static void saveNewItem(Item item) throws ClassNotFoundException, SQLException, IOException {
		con=DBConnection.openConnection();
		pre=null;
		set=null;
		String sql = null;
		try(InputStream filecontent=item.getFile()){
			System.out.println("id:"+item.getRestaurant_id());
			sql="insert into items (items_photo,items_name,items_price,restaurant_id,category) values (?,?,?,?,?)";
			System.out.println("Adding new Menu is working for database.");
			pre=con.prepareStatement(sql);
			pre.setBinaryStream(1, filecontent);
			pre.setString(2, item.getItem_Name());
			pre.setInt(3, item.getPrice());
			pre.setInt(4, item.getRestaurant_id());
			pre.setString(5, item.getCategory());
			pre.executeUpdate();
			System.out.println("Successfully save in Database");
		}finally {
			if(pre!=null)pre.close();
			if(con!=null)con.close();
		}
	}
	
	public static List<Item> displayItems(int resId) throws  SQLException, ClassNotFoundException {
		System.out.println("DisplayItems DAO is working.");
		List<Item> menuList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from items where restaurant_id="+resId;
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
	
	public static void deleteItem(int item_id,int res_id) throws ClassNotFoundException, SQLException {
		con=DBConnection.openConnection();
		String sql="delete from items where items_id=? and restaurant_id="+res_id;
		pre=con.prepareStatement(sql);
		pre.setInt(1, item_id);
		pre.executeUpdate();
		System.out.println("Successfully deleted.");
	}
	
	public static void editItem(Item itm) throws ClassNotFoundException, SQLException {
		System.out.println("EditItem DAO is started.");
		con=DBConnection.openConnection();
		String sql="update items set items_name=?, items_price=?, category=? where restaurant_id="+itm.getRestaurant_id();
		pre=con.prepareStatement(sql);
		pre.setString(1, itm.getItem_Name());
		pre.setInt(2, itm.getPrice());
		pre.setString(3, itm.getCategory());
		pre.executeUpdate();
		System.out.println("Successfully edited.");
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

	public static void addNewPromotion(Promotions promotion) throws ClassNotFoundException, SQLException {
		System.out.println("Adding new Promotion database process started.");
		con=DBConnection.openConnection();
		String sql="insert into promotions (restaurant_id, promotion_header, promotion_detail,due_date) values (?,?,?,?); ";
		pre=con.prepareStatement(sql);
		pre.setInt(1, promotion.getRes_id());
		pre.setString(2, promotion.getPromotion_header());
		pre.setString(3, promotion.getPromotion_detail());
		pre.setString(4, promotion.getDue_date());
		pre.executeUpdate();
		System.out.println("Successfully added new promotion.");
	}

	public static void editPromotion(Promotions promotion) throws ClassNotFoundException, SQLException {
		System.out.println("Edit Promotion database started.");
		con=DBConnection.openConnection();
		String sql="update table promotions set promotion_header=?, promotion_detail=?, due_date=? where promotion_id=?";
		pre=con.prepareStatement(sql);
		pre.setString(1, promotion.getPromotion_header());
		pre.setString(2, promotion.getPromotion_detail());
		pre.setString(3, promotion.getDue_date());
		pre.setInt(4, promotion.getPromotion_id());
		pre.executeUpdate();
		System.out.println("Edited promotion.");
	}

	public static void deletePromotion(Promotions promotion) throws ClassNotFoundException, SQLException {
		System.out.println("Delete Promotion database started.");
		con=DBConnection.openConnection();
		String sql="delete from promotions where promotion_id=?";
		pre=con.prepareStatement(sql);
		pre.setInt(1, promotion.getPromotion_id());
		pre.executeUpdate();
		System.out.println("Successfully deleted promotion");
	}

	public static List<Promotions> displayPromotions(int restaurant_id) throws ClassNotFoundException, SQLException {
		System.out.println("Display Promotions database started.");
		List<Promotions> promoList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from promotions where restaurant_id="+restaurant_id;
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Promotions promo=new Promotions();
			promo.setPromotion_id(set.getInt("promotion_id"));
			promo.setRes_id(set.getInt("restaurant_id"));
			promo.setPromotion_header(set.getString("promotion_header"));
			promo.setPromotion_detail(set.getString("promotion_detail"));
			promo.setDue_date(set.getString("due_date"));
			promoList.add(promo);
		}
		return promoList;
	}

	public static List<Feedback> displayFeedback(int restaurant_id) throws ClassNotFoundException, SQLException {
		System.out.println("Feedback DAO start.");
		List<Feedback> feedList=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from feedback where restaurant_id="+restaurant_id;
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Feedback feed=new Feedback();
			feed.setFeedback_id(set.getInt("feed_back_id"));
			feed.setDescription(set.getString("description"));
			feed.setRestaurant_id(restaurant_id);
			feed.setDate(set.getDate("date"));
			feedList.add(feed);
		}
		System.out.println("Successfully return feedback list");
		return feedList;
	}

	public static List<Bookings> getBookings(int restaurant_id) throws ClassNotFoundException, SQLException {
		System.out.println("Booking DAO start.");
		List<Integer> ids=new ArrayList<>();
		List<Bookings> bookingList=new ArrayList<>();
		con=DBConnection.openConnection();
		
		String sql1="select booking_voucher_id from booking_voucher where restaurant_id="+restaurant_id+" and confirm='pending'";
		set=sta.executeQuery(sql1);
		while(set.next()) {
			System.out.println("First voucher_id"+set.getInt("booking_voucher_id"));
			ids.add(set.getInt("booking_voucher_id"));
		}
		
		for(int j=0;j<ids.size();j++) {
			List<Item> itemList=new ArrayList<>();
			Bookings book=new Bookings();
			System.out.println("Looping id="+ids.get(j));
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
		System.out.println("Successfully return bookingList.");
		return bookingList;
	}

	public static void changeBookingState(BookingNoti noti) throws ClassNotFoundException, SQLException {
		con=DBConnection.openConnection();
		String sql="update table booking_voucher set confirm='process',actual_amount=? where booking_voucher_id="+noti.getBooking_voucher_id();
		pre=con.prepareStatement(sql);
		pre.setInt(1, noti.getActual_money());
		pre.executeUpdate();
		pre.close();
		
		String sql2="insert into booking_noti (booking_voucher_id,member_id,back_description,restaurant_id,noti) values (?,?,?,?,?)";
		pre=con.prepareStatement(sql2);
		pre.setInt(1, noti.getBooking_voucher_id());
		pre.setInt(2, noti.getMember_id());
		pre.setString(3, noti.getBack_description());
		pre.setInt(4, noti.getRes_id());
		pre.setString(5, "fromOwner");
		pre.executeUpdate();
		System.out.println("Successfully changBookingState");
	}

	public static List<Bookings> displayCompletedBooking(int restaurant_id) throws ClassNotFoundException, SQLException {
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

	public static void endOrder(int v_id, int restaurant_id) throws ClassNotFoundException, SQLException {
		con=DBConnection.openConnection();
		String sql="update table voucher set confirm='completed' where voucher_id="+v_id+"and restaurant_id="+restaurant_id;
		pre=con.prepareStatement(sql);
		pre.executeUpdate();
		System.out.println("Successfully endedOrder.");
	}

	public static void endBooking(int bv_id, int restaurant_id) throws ClassNotFoundException, SQLException {
		con=DBConnection.openConnection();
		String sql="UPDATE booking_voucher SET confirm = 'completed' WHERE booking_voucher_id = ? AND restaurant_id = ?";
		pre=con.prepareStatement(sql);
		pre.setInt(1, bv_id);
		pre.setInt(2, restaurant_id);
		pre.executeUpdate();
		System.out.println("Successfully endedBooking");
	}

	public static List<Bookings> displayProcessBooking(int restaurant_id) throws ClassNotFoundException, SQLException {
		con=DBConnection.openConnection();
		List<Integer> ids=new ArrayList<Integer>();
		List<Bookings> bookingList=new ArrayList<>();
	
		String sql1="select booking_voucher_id from booking_voucher where restaurant_id="+restaurant_id+" and confirm='confirmed'";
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

	public static void saveMsg(Message msg) throws ClassNotFoundException, SQLException {
		con=DBConnection.openConnection();
		String sql="insert into message (message,owner_id,phone_number) values (?,?,?);";
		pre=con.prepareStatement(sql);
		pre.setString(1, msg.getMsg());
		pre.setInt(2, msg.getOwner_id());
		pre.setLong(3, msg.getPhone_number());
		pre.executeUpdate();
	}
	
	public static List<Message> getMyMsg(int id) throws ClassNotFoundException, SQLException{
		List<Message> msglist=new ArrayList<>();
		con=DBConnection.openConnection();
		String sql="select* from message where owner_id="+id;
		sta=con.createStatement();
		set=sta.executeQuery(sql);
		while(set.next()) {
			Message msg=new Message();
			msg.setDate(set.getDate("date"));
			msg.setMsg(set.getString("message"));
			msglist.add(msg);
		}
		return msglist;
	}
}
