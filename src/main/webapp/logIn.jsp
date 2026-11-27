<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<link rel="stylesheet" type="text/css" href="logIn.css">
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
	<p id="message" style="font-size:13px;color:red">${MSG}</p>
	 <p id="mess">${message}</p>
	   	<form id="loginForm" action="${pageContext.request.contextPath}/LogInController?action=login" method="post">
	    	<table id="ta">
	    		<caption id="ava">Log In</caption>
	    		
	    			
	    		
		        <tr>
		        	<td>
		        		<label for="name">Username:</label>
		        	</td>
		        	<td>
		        		<input class="boo" type="text" id="lname" name="name" placeholder="Enter username" required>
		        	</td>
		    	</tr>

		    	<tr>
		        	<td>
		        		<label for="password">Password:</label>
		        	</td>
			        <td>
			        	<input class="boo" type="password" id="lpassword" name="password" required>
			        	<span id="passwordError" class="error"></span>
			        </td>
			    </tr>
			</table>
	        
	    	<input id="sub" type="submit" value="Log In">
	    	<div id="signup">Don't you have any account?
	    		<a href="signUp.jsp" id="signupLink">Sign Up</a>
	    	</div>
	    </form>
	</div>
</body>
</html>