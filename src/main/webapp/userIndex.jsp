<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="${pageContext.request.contextPath}/app.css">
<title>User Index Page</title>
</head>
<body>
	<h1>FOODILES'HUB</h1>
	<div id="links">
		<a>Home</a>
		<a>Feedback</a>
		<a>Booking</a>
		<a>Account</a>
	</div>
	<div>
		<img src="Photos\latekuu.gif" width="400" id="late">
		<p id="p1">We intend to save time for ordering breakfast,snacks and drinks that you want to order from UCSY's Canteen.We are ready to give the best service for you.By using our website, let prevent from wasting your precious time.</p>
		<p id="wino">Harmut will serve the best for you.</p>
	</div>
	<div id="restaurant">
		<h2>Restaurants of FOODIES'HUB.</h2>
		<div id="showRes">
			<c:forEach items="${resList }" var="res">
				<div id="res_photo">
					<img src="${pageContext.request.contextPath}/GetImages?action=displayRestaurantPhoto&res_id=${res.restaurant_id}" width="200"></img><br>
				</div>
				<div id="res_information">
					<h4>${res.restaurant_name }</h4>
					<label>Operating Hour:	:${res.operating_hour }</label>
					<label>Phone Number:	:${res.res_phone }</label>
					<a href="${pageContext.request.contextPath}/RestaurantController?action=restaurantDetail&res_id=${res.restaurant_id}">Go to Menu</a>
				</div>
			</c:forEach>
			<br><br>
		</div>
	</div>
</body>
</html>