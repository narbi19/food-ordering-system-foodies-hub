<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="${pageContext.request.contextPath}/app.css">
<title>Owner Index Page</title>
</head>
<body class="owner-dashboard">
	<div id="head">
		<h1>FOODIES'HUB</h1>
		<h2>${RestaurantName}</h2>
	</div>
	<div id="main">
		<div id="controlButton">
			<div class="btn[9]" id="btn1"><a href="#orders" class="links">Confirm Orders</a></div>
			<div class="btn[9]" id="btn4"><a href="#booking" class="links">Confirm Bookings</a></div>
			<div class="btn[9]" id="btn"><a href="#Processing" class="links">To Deliver Orders</a></div>
			<div class="btn[9]" id="btn"><a href="#Processing" class="links">Not Celebrate Bookings</a></div>
			<div class="btn[9]" id="btn2"><a href="#newItems" class="links">Add New Menus</a></div>
			<div class="btn[9]" id="btn5"><a href="#feedback" class="links">Feedback</a></div>
			<div class="btn[9]" id="btn6"><a href="#promotions" class="links">Promotion</a></div>
			<div class="btn[9]" id="btn7"><a href="#salesOverview" class="links">Sales Overview</a></div>
			<div class="btn[9]" id="btn8"><a href="#myComplements" class="links">My Orders</a></div>
			<div class="btn[9]" id="btn3"><a href="#myMenus" class="links">My Menus</a></div>
			<div class="btn[9]" id="btn9"><a href="#sendMessages" class="links">Send Message to Admin</a></div>
		</div>
		<div id="orders">
			<label>To Confirm Orders</label>
			<h2>${orderMsg }</h2>
			<c:forEach items="${PendingOrders }" var="order">
				<table border="1">
					<tr>
						<td>Name:${order.customer_Name }</td>
						<td>Location:${order.location }</td>
					</tr>
					<tr>
						<td>Phone:${order.phoneNo }</td>
						<td>Date:${order.date }</td>
					</tr>
					<tr>
						<td colspan=2>
							<table >
								<tr>
									<td>Items</td>
									<td>Quantity</td>
									<td>Price</td>
								</tr>
								<c:forEach items="${order.items }" var="item">
									<tr>
										<td>${item.item_Name }</td>
										<td>${item.quantity }</td>
										<td>${item.price }</td>
									</tr>
								</c:forEach>
						</table>
						</td>
					</tr>
					<tr>
						<td colspan=2 align="right">Total Price: :${order.totalPrice }</td>
					</tr>
					<tr>
						<td colspan=2 align="right"><a href="${pageContext.request.contextPath}/OwnerController?action=confirm&voucher_id=${order.voucher_id}" >Confirm</a>
					</tr>
				</table>
			</c:forEach>
		</div>
		
		<div id="booking">
			<br><label>To Confirm Booking</label><br>
			<label>${bookingMsg }</label>
			<div id="ConfirmBooking">
				<c:forEach items="${bookingsList }" var="book">
					<label>Name:	:${book.full_name }</label><br>
					<label>Phone no:	:${book.phone_number }</label><br>
					<label>Celebrate Date:	:${book.celebrate_date }</label><br>
					<table>
						<tr>
							<td>Item Name</td>
							<td>Quantity</td>
							<td>Price</td>
						</tr>
						<c:forEach items="${book.items }" var="item">
							<tr>
								<td>${item.item_Name }</td>
								<td>${item.quantity }</td>
								<td>${item.price }</td>
							</tr>	
						</c:forEach>
					</table>
					<label>Description:	:${book.description }</label><br>
					<label>Predict Amount:	:${book.predict_money }</label><br>
					<form action="${pageContext.request.contextPath}/OwnerController?action=sendBookingNoti&book_id=${book.book_id}&member_id=${book.member_id}" method="post">
						<label>Back Description:	:</label>
						<textarea rows="5" cols="20" name="back_description"></textarea><br>
						<label>Actual Amount:	:</label><input type="text" name="actual_money" required="" value="${book.actual_money }"><br>
						<input type="hidden" name="member_id" value="${book.member_id }">
						<input type="hidden" name="res_id" value="${book.res_id }">
						<c:if test="${book.member_id != 0}">
                    		<input type="submit" value="Confirm">
               	 		</c:if>
                
                		<c:if test="${book.member_id == 0}">
                    		<a href="tel:${book.phone_number}">
                       	 		<button type="button">Call: ${book.phone_number}</button>
                    		</a>
                		</c:if>
					</form>
				</c:forEach>
			</div>
		</div>
		<div id="Processing">
			<div id="processingOrders">
				<br><label>Orders</label><br>
				<label>${processingOrderMsg }</label>
				<c:forEach items="${processingOrderLists }" var="myorder">
				<table border="1">
					<tr>
						<td>Name:${myorder.customer_Name }</td>
						<td>Location:${myorder.location }</td>
					</tr>
					<tr>
						<td>Phone:${myorder.phoneNo }</td>
						<td>Date:${myorder.date }</td>
					</tr>
					<tr>
						<td colspan=2>
							<table >
								<tr>
									<td>Items</td>
									<td>Quantity</td>
									<td>Price</td>
								</tr>
								<c:forEach items="${myorder.items }" var="myitem">
									<tr>
										<td>${myitem.item_Name }</td>
										<td>${myitem.quantity }</td>
										<td>${myitem.price }</td>
									</tr>
								</c:forEach>
								<tr>
										<td colspan=2 align="right">Total Price: :${myorder.totalPrice }</td>
								</tr>
								<tr>
									<td><a href="${pageContext.request.contextPath}/OwnerController?action=delieveredOrder&voucher_id=${myorder.voucher_id}">Delievered</a></td>
								</tr>
						</table>
						</td>
					</tr>
				</table>
			</c:forEach>
			</div>
			<div id="processingBooking">
				<br><label>Booking</label><br>
				<label>${processingBookingMsg }</label>
				<c:forEach items="${processingBookingList }" var="comB">
				<label>Name:	:${comB.full_name }</label><br>
					<label>Phone no:	:${comB.phone_number }</label><br>
					<label>Celebrate Date:	:${comB.celebrate_date }</label><br>
					<table>
						<tr>
							<td>Item Name</td>
							<td>Quantity</td>
							<td>Price</td>
						</tr>
						<c:forEach items="${comB.items }" var="item">
							<tr>
								<td>${item.item_Name }</td>
								<td>${item.quantity }</td>
								<td>${item.price }</td>
							</tr>	
						</c:forEach>
					</table>
					<label>Description:	:${comB.description }</label><br>
					<label>Actual Amount:	:${comB.actual_money }</label><br>
					<a href="${pageContext.request.contextPath}/OwnerController?action=celebrateBooking&booking_voucher_id=${comB.book_id}">Delievered</a>
			</c:forEach>
			</div>
		</div>
		<div id="newItems">
			<br><label>To Add New Items</label><br>
			<div id="addingSteps">
				<form action="${pageContext.request.contextPath}/OwnerController?action=newItems" method="post" enctype="multipart/form-data">
					<label>Add Menu Photos:</label><input type="file" name="image"><br>
					<label>Add Menu Name:</label><input type="text" name="itemName"><br>
					<label>Add Price :</label><input type="text" name="itemPrice"><br>
					<label>Add Category:</label>
					<select name="category">
						<option value="Breakfast">Breakfast</option>
						<option value="Lunch">Lunch</option>
						<option value="Snack">Snack</option>
						<option value="Drink">Drink</option>
					</select>
					<input type="submit" value="OK">
				</form>
			</div>
		</div>
		<div id="myMenus">
			<label>My Menus</label>
			<div id="card">
				<h2>${itemsMsg }</h2>
				<br><label>Breakfast Menus</label><br>
				<c:forEach items="${breakfastList }" var="item">
					<form action="${pageContext.request.contextPath}/OwnerController?action=itemEdit" method="post" enctype="multipart/form-data">
						<img src="${pageContext.request.contextPath}/GetImages?action=displayItemsToCheck&item_Id=${item.item_Id}&res_id=${item.restaurant_id}"></img>
						<label>Name:	:</label><input type="text" name="item_Name" value="${item.item_Name }"><br>
						<label>Price:	:</label><input type="text" name="price" value="${item.price }"><br>
						<label>Category:	:</label><input type="text" name="category" value="${item.category }"><br>
						<label>Note:	:"Edit" button ကို မနှိပ်ခင်မှာ ပြင်လိုသော data ကို အရင်ဉီးစွာပြင်ဆင်ပါ။</label>
						<input type="hidden" name="item_Id" value="${item.item_Id }">
						<input type="hidden" name="res_id" value="${item.restaurant_id }">
						<a href="${pageContext.request.contextPath}/OwnerController?action=itemDelete&item_Id=${item.item_Id}&res_id=${item.restaurant_id}">Delete</a>
						<input type="submit" value="Edit">
					</form>
				</c:forEach>
				<br><label>Lunch Menus</label><br>
				<c:forEach items="${lunchList }" var="item">
					<form action="${pageContext.request.contextPath}/OwnerController?action=itemEdit" method="post" enctype="multipart/form-data">
						<img src="${pageContext.request.contextPath}/GetImages?action=displayItemsToCheck&item_Id=${item.item_Id}&res_id=${item.restaurant_id}"></img>
						<label>Name:	:</label><input type="text" name="item_Name" value="${item.item_Name }"><br>
						<label>Price:	:</label><input type="text" name="price" value="${item.price }"><br>
						<label>Category:	:</label><input type="text" name="category" value="${item.category }"><br>
						<label>Note:	:"Edit" button ကို မနှိပ်ခင်မှာ ပြင်လိုသော data ကို အရင်ဉီးစွာပြင်ဆင်ပါ။</label>
						<input type="hidden" name="item_Id" value="${item.item_Id }">
						<input type="hidden" name="res_id" value="${item.restaurant_id }">
						<a href="${pageContext.request.contextPath}/OwnerController?action=itemDelete&item_Id=${item.item_Id}&res_id=${item.restaurant_id}">Delete</a>
						<input type="submit" value="Edit">
					</form>
				</c:forEach>
				<br><label>Snack Menus</label><br>
				<c:forEach items="${snackList }" var="item">
					<form action="${pageContext.request.contextPath}/OwnerController?action=itemEdit" method="post" enctype="multipart/form-data">
						<img src="${pageContext.request.contextPath}/GetImages?action=displayItemsToCheck&item_Id=${item.item_Id}&res_id=${item.restaurant_id}"></img>
						<label>Name:	:</label><input type="text" name="item_Name" value="${item.item_Name }"><br>
						<label>Price:	:</label><input type="text" name="price" value="${item.price }"><br>
						<label>Category:	:</label><input type="text" name="category" value="${item.category }"><br>
						<label>Note:	:"Edit" button ကို မနှိပ်ခင်မှာ ပြင်လိုသော data ကို အရင်ဉီးစွာပြင်ဆင်ပါ။</label>
						<input type="hidden" name="item_Id" value="${item.item_Id }">
						<input type="hidden" name="res_id" value="${item.restaurant_id }">
						<a href="${pageContext.request.contextPath}/OwnerController?action=itemDelete&item_Id=${item.item_Id}&res_id=${item.restaurant_id}">Delete</a>
						<input type="submit" value="Edit">
					</form>
				</c:forEach>
				<br><label>Drink Menus</label><br>
				<c:forEach items="${drinkList }" var="item">
					<form action="${pageContext.request.contextPath}/OwnerController?action=itemEdit" method="post" enctype="multipart/form-data">
						<img src="${pageContext.request.contextPath}/GetImages?action=displayItemsToCheck&item_Id=${item.item_Id}&res_id=${item.restaurant_id}"></img>
						<label>Name:	:</label><input type="text" name="item_Name" value="${item.item_Name }"><br>
						<label>Price:	:</label><input type="text" name="price" value="${item.price }"><br>
						<label>Category:	:</label><input type="text" name="category" value="${item.category }"><br>
						<label>Note:	:"Edit" button ကို မနှိပ်ခင်မှာ ပြင်လိုသော data ကို အရင်ဉီးစွာပြင်ဆင်ပါ။</label>
						<input type="hidden" name="item_Id" value="${item.item_Id }">
						<input type="hidden" name="res_id" value="${item.restaurant_id }">
						<a href="${pageContext.request.contextPath}/OwnerController?action=itemDelete&item_Id=${item.item_Id}&res_id=${item.restaurant_id}">Delete</a>
						<input type="submit" value="Edit">
					</form>
				</c:forEach>
			</div>
		</div>
		
		<div id="feedback">
			<br><label>My Restaurant Feedbacks</label><br>
			<h2>${feedbackMsg }</h2>
			<div id="myFeedback">
				<c:forEach items="${feedbackList }" var="feedback">
					<label>${feedback.date }</label><br>
					<label>${feedback.description }</label><br>
				</c:forEach>
			</div>
		</div>
		
		<div id="promotions">
			<br><label>My Promotions</label><br>
			<h2>${promotionMsg }</h2>
			<div id="myPromotions">
				<c:forEach items="${promotionList }" var="promotion">
					<form action="${pageContext.request.contextPath}/OwnerController?action=promotionEdit&promotion_id=${promotion.promotion_id}&res_id=${promotion.res_id}" method="">
						<h3><textarea id="promotionHeader" name="p_header" rows="2" cols="50">${promotion.promotion_header }</textarea><br><br></h3>
						<textarea id="pomotionbody" name="p_detail" rows="2" cols="70">${promotion.promotion_detail }</textarea><br><br>
						<label>Due_Date</label><input type="text" name="due_date" value="${promotion.due_date }">
						<input type="submit" value="edit"><br><br>
						<input type="hidden" name="promotion_id" value="${promotion.promotion_id }">
						<input type="hidden" name="res_id" value="${promotion.res_id }">
						<a href="${pageContext.request.contextPath}/OwnerController?action=promotionDelete&promotion_id=${promotion.promotion_id}&res_id=${promotion.res_id}">Delete</a>
					</form>
				</c:forEach>
			</div>
			<div id="addingPromotions">
				<br><label>To Add New Promotions</label><br>
				<form action="${pageContext.request.contextPath}/OwnerController?action=promotions" method="post" enctype="multipart/form-data">
					<label>ADD Promotion Header:</label>
					<textarea id="promotionHeader" name="p_header" rows="4" cols="50"></textarea><br><br>
					<label>ADD Detail for Promotion:</label>
					<textarea id="pomotionbody" name="p_detail" rows="6" cols="70"></textarea><br><br>
					<label>Due_date</label><input type="text" name="due_date">
        			<input type="submit" value="Add">
				</form>
			</div>
		</div>
		
		<div id="salesOverview">
			<div id="annualSales">
				<br><label>AnnualSales</label><br>
				<p id="annual">${annualSalesNote }<br>
				<table>
					<tr>
							<td>Year</td>
							<td>Total_Sales</td>
					</tr>
					<c:forEach items="${annualList }" var="annual">
						<tr>
							<td>${annual.year }</td>
							<td>${annual.total_sales }</td>
						</tr>
					</c:forEach>
				</table>
			</div>
			<div id="monthlySales">
				<br><label>MonthlySales</label><br>
				<p id="monthly">${monthlySalesNote }<br>
				<table>
					<tr>
							<td>Year</td>
							<td>Month</td>
							<td>Total_Sales</td>
					</tr>
					<c:forEach items="${monthlyList }" var="month">
						<tr>
							<td>${month.year }</td>
							<td>${month.month }</td>
							<td>${month.total_sales }</td>
						</tr>
					</c:forEach>
				</table>
			</div>
			<div id="weeklySales">
				<br><label>WeeklySales</label><br>
				<p id="weekly">${weeklySalesNote }<br>
				<table>
					<tr>
						<td>Year</td>
						<td>Month</td>
						<td>Week</td>
						<td>Total_Sales</td>
					</tr>
					<c:forEach items="${weeklyList }" var="week">
						<tr>
							<td>${week.year }</td>
							<td>${week.month }</td>
							<td>${week.week }</td>
							<td>${week.total_sales }</td>
						</tr>
					</c:forEach>
				</table>
			</div>
			<div id="dailySales">
				<br><label>DailySales</label><br>
				<p id="daily">${dailySalesNote }<br>
				<table>
					<tr>
							<td>Year</td>
							<td>Month</td>
							<td>Week</td>
							<td>Day</td>
							<td>Total_Sales</td>
					</tr>
					<c:forEach items="${dailyList }" var="day">
						<tr>
							<td>${day.year }</td>
							<td>${day.month }</td>
							<td>${day.week }</td>
							<td>${day.day }</td>
							<td>${day.total_sales }</td>
						</tr>
					</c:forEach>
				</table>
			</div>
			<div id="BestSellingItems">
				<div id="forweekly">
					<h2>Top 3 selling Items during this week...</h2>
					<table>
						<tr>
							<td>Items Name</td>
							<td>Month</td>
							<td>Week Start Date</td>
							<td>Week End Date</td>
							<td>Total_quantity_sold</td>
							<td>Total_sales</td>
						</tr>
						<c:forEach items="${weeklyItemList }" var="item">
							<tr>
								<td>${item.name }</td>
								<td>${item.month }</td>
								<td>${item.startDate }</td>
								<td>${item.endDate }</td>
								<td>${item.quantity }</td>
								<td>${item.sales }</td>
							</tr>
						</c:forEach>
					</table>
				</div>
				<div id="formonthly">
					<h2>Top 3 selling items during this month...</h2>
					<h4>${formMonthlyMsg }</h4>
					<table>
						<tr>
							<td>Items Name</td>
							<td>Month</td>
							<td>Total_quantity_sold</td>
							<td>Total_sales</td>
						</tr>
						<c:forEach items="${monthlyItemList }" var="item">
							<tr>
								<td>${item.name }</td>
								<td>${item.month }</td>
								<td>${item.quantity }</td>
								<td>${item.sales }</td>
							</tr>
						</c:forEach>
					</table>
				</div>
			</div>
		</div>
		<div id="myComplements">
			<br><label>My Completed Orders and Booking Orders</label>
			<h2>${orderMsg }</h2>
			<br><label>Orders</label>
			<c:forEach items="${myOrderLists }" var="myorder">
				<table border="1">
					<tr>
						<td>Name:${myorder.customer_Name }</td>
						<td>Location:${myorder.location }</td>
					</tr>
					<tr>
						<td>Phone:${myorder.phoneNo }</td>
						<td>Date:${myorder.date }</td>
					</tr>
					<tr>
						<td colspan=2>
							<table >
								<tr>
									<td>Items</td>
									<td>Quantity</td>
									<td>Price</td>
								</tr>
								<c:forEach items="${myorder.items }" var="myitem">
									<tr>
										<td>${myitem.item_Name }</td>
										<td>${myitem.quantity }</td>
										<td>${myitem.price }</td>
									</tr>
								</c:forEach>
								<tr>
										<td colspan=2 align="right">Total Price: :${myorder.totalPrice }</td>
								</tr>
						</table>
						</td>
					</tr>
				</table>
			</c:forEach>
			<br><label>Bookings</label><br>
			<label>${CompleteBookingMsg }</label>
			<c:forEach items="${completedBookingList }" var="comB">
				<label>Name:	:${comB.full_name }</label><br>
					<label>Phone no:	:${comB.phone_number }</label><br>
					<label>Celebrate Date:	:${comB.celebrate_date }</label><br>
					<table>
						<tr>
							<td>Item Name</td>
							<td>Quantity</td>
							<td>Price</td>
						</tr>
						<c:forEach items="${comB.items }" var="item">
							<tr>
								<td>${item.item_Name }</td>
								<td>${item.quantity }</td>
								<td>${item.price }</td>
							</tr>	
						</c:forEach>
					</table>
					<label>Description:	:${comB.description }</label><br>
					<label>Total_price:	:${comB.actual_money }</label><br>
			</c:forEach>
		</div>
		<div id="sendMessages">
			<div id="sendMsg">
				<form action="${pageContext.request.contextPath}/OwnerController?action=sendMsg">
					<label>Type Here</label><br>
					<textarea rows="4" cols="15" name="msg"></textarea><input type="submit" value="send"><br>
				</form>
			</div>
			<div id="myMsg">
				<h4>${msg }</h4>
				<c:forEach items="${messageList }" var="msg">
					<label>Date:	:${msg.date }</label><br>
					<label>${msg.messages }</label><br>
					<label><a href="tel:${msg.phone_number}"><button type="button">Call: ${msg.phone_number}</button></a></label><br>
				</c:forEach>
			</div>
		</div>
	</div>
</body>
</html>