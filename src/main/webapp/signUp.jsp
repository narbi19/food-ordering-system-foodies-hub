<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<link rel="stylesheet" type="text/css" href="signUp.css">
	<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/app.css">
	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css" integrity="sha512-z3gLpd7yknf1YoNbCzqRKc4qyor8gaKU1qmn+CShxbuBusANI9QpRohGBreCFkKxLhei6S9CQXFEbbKuqLg0DA==" crossorigin="anonymous" referrerpolicy="no-referrer" />
	<title>FOODIES'HUB</title>
</head>
<body>
	<div id="head">
		<h1>FOODIES'HUB</h1>
		<table id="link">
			<tr>
				<td><a href="home.html" id="li">Home</a></td>
				<td><a href="about.html" id="li">About Us</a></td>
				<td><a href="feed.html" id="li">Feedback</a></td>
				<td><a href="book.html" id="li">Booking</a></td>
				<td><a href="profile.html" id="li"><i class="fa-regular fa-user" style="color: #fafdff;"></i></a></td>
			</tr>
		</table>
	</div>
	
	<div id="create">
	   	<form id="signupForm" action="${pageContext.request.contextPath}/SignUpController?action=signup" method="post">
	    	<table id="ta">
	    		<caption id="ava">Sign Up</caption>
		        <tr>
		        	<td>
		        		<label for="name">Username:</label>
		        	</td>
		        	<td>
		        		<input class="boo" type="text" id="name" name="name" placeholder="Enter username" required>
		        	</td>
		    	</tr>
	
		        <tr>
		        	<td>
		        		<label for="phoneNo">Phone Number:</label>
		        	</td>
		        	<td>
		        		<input class="boo" type="tel" id="phoneNo" name="phoneNo" placeholder="09********" required>
		    		</td>
		    	</tr>
	
		        <tr>
		        	<td>
		        		<label for="email">Email:</label>
		        	</td>
		        	<td>
		        		<input class="boo" type="email" id="email" name="email" placeholder="Only UCSY-mail" required>
		        		<span id="emailError" class="error"></span>
		        	</td>
		        </tr>
		        
		        <tr>
		        	<td>
		        		<label for="password">Password:</label>
		        	</td>
			        <td>
			        	<input class="boo" type="password" id="password" name="password" placeholder="Please be strong!" required>
			        	<span id="passwordError" class="error"></span>
			        </td>
			    </tr>
			</table>
	        
	    	<input id="sub" type="submit" value="Sign Up">
	    </form>
	</div>
		
	
</body>
</html>