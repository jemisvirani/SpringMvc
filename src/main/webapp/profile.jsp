<%@ page import="model.User" %>

<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>Hello</title>
</head>
<body>
<%
    User user = (User) session.getAttribute("session_user");
%>

<h2>Welcome</h2>

<h3>Name : <%= user.getName() %></h3>
<h3>Email : <%= user.getEmail() %></h3>
<h3>City : <%= user.getCity() %></h3>

<a href="logout">Logout</a>
</body>
</html>