<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="${pageContext.request.contextPath}/app.css">
<title>Admin Index Page</title>
</head>
<body class="admin-restaurant-dashboard">
	<div id="btn">
		<button>Owner Information</button>
		<button>Menu Lists</button>
		<button>Order Lists</button>
		<button>Booking Lists</button>
		<button>Promotions</button>
		<button>Customers Feedback</button>
		<button>Sales Overview</button>
	</div>
	<br><br>
	<div id="restaurant">
		<label>${res.restaurant_name }</label><br>
		<img src="${pageContext.request.contextPath}/GetImages?action=displayRestaurantPhoto&res_id=${res.restaurant_id}" width="200"></img><br>
		<label>Operating Hour:	:${res.operating_hour }</label><br>
	</div>
	<br><br>
	<div id="ownerInformation">
		<h3>Owner Informations</h3>
		<label>Owner Name:	:${res.owner_name }</label><br>
		<label><a href="tel:${res.phone_number}"><button type="button">Call: ${res.phone_number}</button></a></label><br>
		<label>Email:	:${res.owner_mail }</label>
	</div>
	<br><br>
	<div id="menuLists">
		<h3>Menus</h3><br><br>
		<h5>${menuMsg }</h5><br><br>
		<div id="breakfast">
		<h4>Breakfast</h4><br><br>
			<c:forEach items="${breakfastList }" var="item">
				<img src="${pageContext.request.contextPath}/GetImages?action=displayItemsToCheck&item_Id=${item.item_Id}&res_id=${item.restaurant_id}"></img>
				<label>${item.item_Name }</label><br>
				<label>Price:	:${item.price }</label><br>
				<input type="hidden" name="item_Id" value="${item.item_Id }">
				<input type="hidden" name="res_id" value="${item.restaurant_id }">
			</c:forEach>
		</div>
		<br><br>
		<div id="lunch">
			<h4>Luch</h4><br><br>
			<c:forEach items="${lunchList }" var="item">
				<img src="${pageContext.request.contextPath}/GetImages?action=displayItemsToCheck&item_Id=${item.item_Id}&res_id=${item.restaurant_id}"></img>
				<label>${item.item_Name }</label><br>
				<label>Price:	:${item.price }</label><br>
				<input type="hidden" name="item_Id" value="${item.item_Id }">
				<input type="hidden" name="res_id" value="${item.restaurant_id }">
			</c:forEach>
		</div>
		<br><br>
		<div id="snack">
			<h4>Snack</h4><br><br>
			<c:forEach items="${snackList }" var="item">
				<img src="${pageContext.request.contextPath}/GetImages?action=displayItemsToCheck&item_Id=${item.item_Id}&res_id=${item.restaurant_id}"></img>
				<label>${item.item_Name }</label><br>
				<label>Price:	:${item.price }</label><br>
				<input type="hidden" name="item_Id" value="${item.item_Id }">
				<input type="hidden" name="res_id" value="${item.restaurant_id }">
			</c:forEach>
		</div>
		<br><br>
		<div id="drink">
			<h4>Drink</h4><br><br>
			<c:forEach items="${drinkList }" var="item">
				<img src="${pageContext.request.contextPath}/GetImages?action=displayItemsToCheck&item_Id=${item.item_Id}&res_id=${item.restaurant_id}"></img>
				<label>${item.item_Name }</label><br>
				<label>Price:	:${item.price }</label><br>
				<input type="hidden" name="item_Id" value="${item.item_Id }">
				<input type="hidden" name="res_id" value="${item.restaurant_id }">
			</c:forEach>
		</div>
	</div>
	<br><br>
	<div id="orderLists">
		<h3>Orders</h3><br><br>
		<h5>${orderMsg }</h5><br><br>
		<br>
		<c:forEach items="${orderList }" var="order">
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
							<tr>
								<td colspan=2 align="right">Total Price: :${order.totalPrice }</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</c:forEach>
	</div>
	<br><br>
	<div id="bookingLists">
		<h3>Bookings</h3><br><br>
		<h5>${bookingMsg }</h5><br><br>
		<c:forEach items="${bookingList }" var="comB">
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
	<br><br>
	<div id="promotions">
		<h3>Promotions</h3><br><br>
		<h4>${promotionMsg }</h4>
		<c:forEach items="${promotionList }" var="pro">
			<label>${pro.promotion_header }</label><br>
			<label>${pro.promotion_detail }</label><br>
			<label>Due Date:	:${pro.due_date }</label><br>
		</c:forEach>
	</div>
	<br><br>
	<div id="customersFeedback">
		<h3>Customers Feedback</h3>
		<h4>${feedbackMsg }</h4>
		<c:forEach items="${feedbackList }" var="feed">
			<label>${feed.date }</label><br>
			<label>${feed.description }</label><br>
		</c:forEach>
	</div>
	<br><br>
	<div id="salesOverview">
		<div id="annualSales">
				<br><h3>AnnualSales</h3>
				<p id="annual">${annualMsg }<br>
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
				<br><h3>MonthlySales</h3>
				<p id="monthly">${monthlyMsg }<br>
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
				<br><h3>WeeklySales</h3>
				<p id="weekly">${weeklyMsg }<br>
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
				<br><h3>DailySales</h3>
				<p id="daily">${dailyMsg }<br>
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
					<h3>Top 3 selling Items during this week...</h3>
					<h4>${weeklyItemMsg }</h4>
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
					<h3>Top 3 selling items during this month...</h3>
					<h4>${monthlyItemMsg }</h4>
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
</body>
</html>