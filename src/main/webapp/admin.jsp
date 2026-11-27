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
<body class="admin-dashboard">
	<div id="btn">
		<button>FOODIES'HUB</button>
		<button>View Restaurants</button>
		<button>View Member</button>
		<button>Add New Restaurant</button>
		<button>View Ads</button>
		<button>Add New Ads</button>
		<button>Messages</button>
	</div><br>
	
	<div id="FOODIES'HUB">
		<c:forEach items="${websiteList }" var="website">
			<label>${website.website_name }</label><br>
			<label>${website.owner_name }</label><br>
			<label>Total Restaurant Count:	:${website.restaurant_count }</label><br>
			<label><button>View Restaurants</button></label><br><br>
			<label>Total User Count:	:${website.member_count }</label><br>
			<label><button>View Member</button></label><br><br>
			<label>Developers</label><br>
				<c:forEach items="${developersList }" var="developer">
					<br>
					<label>${developer.developer_name }</label><br>
					<label>${developer.role }</label><br>
					<label><a href="https://t.me/${developer.telegram}" target="_blank">telegram</a></label><br>
					<label><a href="tel:${developer.phone_number}"><button type="button">Call: ${developer.phone_number}</button></a></label><br>
				</c:forEach>
		</c:forEach><br>
		<div id="profit">
			<h4>We got the main profit from advertisements and now we accepted ${profit.adsCount } advertisements and Our monthly incomes is ${profit.profitAmount }.</h4>
		</div>
	</div>
	<br><br>
	<div id="View Restaurants">
		<h3>Restaurants of FOODIES'HUB</h3><br>
		<c:forEach items="${resList }" var="res">
			<label>${res.restaurant_name }</label><br>
			<img src="${pageContext.request.contextPath}/GetImages?action=displayRestaurantPhoto&res_id=${res.restaurant_id}" width="200"></img><br>
			<label>Operating Hour:	:${res.operating_hour }</label><br>
			<label>Phone Number:	:${res.res_phone }</label>
			<a href="${pageContext.request.contextPath}/AdminController?action=restaurantDetails&res_id=${res.restaurant_id}">Detail</a><br>
		</c:forEach>
		<br><br>
	</div>
	<div id="View Member">
		<h3>Members of FOODIES'HUB</h3><br>
		<c:forEach items="${memberList }" var="member">
			<label>${member.member_id }</label>
			<label>${member.member_name }</label><br>
			<label><a href="tel:${member.phone_number}"><button type="button">Call: ${member.phone_number}</button></a></label><br>
			<label>${member.ucsy_mail }</label><br><br>
		</c:forEach>
	</div>
	<br><br>
	<div id="Add New Restaurant">
		<h3>Add New Restaurant</h3>
		<form action="${pageContext.request.contextPath}/AdminController?action=addNewRestaurant" method="post" enctype="multipart/form-data">
			<label>Restaurant Name:</label><input type="text" name="res_name"><br>
			<label>Restaurant Photo:</label><input type="file" name="res_photo"><br>
			<label>Operating Hours:</label><input type="text" name="op_hour"><br>
			<label>Restaurant Phone Number:</label><input type="text" name="res_phone"><br>
			<label>Owner Name:</label><input type="text" name="owner_name"><br>
			<label>Owner Phone Number:</label><input type="text" name="phone_number"><br>
			<label>Email:</label><input type="text" name="email"><br>
			<label>Password:</label><input type="text" name="psw"><br>
			<input type="submit" value="Create"><br><br>
		</form>
	</div>
	<br><br>
	<div id="View Ads">
		<h3>Advertisements</h3>
		<c:forEach items="${adsList }" var="ads">
			<label>${ads.date }</label><br>
			<label>Due Date:	:${ads.due_date }</label><br>
			<label>${ads.ads_header }</label><br>
			<img src="${pageContext.request.contextPath}/GetImages?action=displayAdsPhoto&ads_id=${ads.ads_id}" width="200"></img><br>
			<label>${ads.ads_body }</label><br>
			<label>Profit:	:${ads.ads_profit }</label><br>
			<a href="${pageContext.request.contextPath}/AdminController?action=deleteAds&ads_id=${ads.ads_id}"></a><br>
		</c:forEach>
	</div>
	<br><br>
	<div id="Add New Ads">
		<h3>Add New Ads</h3>
		<form action="${pageContext.request.contextPath}/AdminController?action=addNewAds" method="post" enctype="multipart/form-data">
			<label>Advertisement Header</label><textarea rows="3"cols="20" name="ads_header"></textarea><br>
			<label>Advertisement Photo</label><input type="file" name="ads_photo"><br>
			<label>Advertisement Body</label><textarea rows="3" cols="20" name="ads_body"></textarea><br>
			<label>Advertisement Profit</label><input type="text" name="ads_profit"><br>
			<label>Due Date</label><input type="text" name="due_date"><br>
			<input type="submit" value="Add">
		</form><br>
	</div>
	<br><br>
	<div id="Message">
		<h3>Messages From Customers</h3>
		<h4>${msg }</h4>
		<c:forEach items="${messageList }" var="msg">
			<label>Date:	:${msg.date }</label><br>
			<label>${msg.messages }</label><br>
			<label><a href="tel:${msg.phone_number}"><button type="button">Call: ${msg.phone_number}</button></a></label><br>
		</c:forEach>
	</div>
</body>
</html>

