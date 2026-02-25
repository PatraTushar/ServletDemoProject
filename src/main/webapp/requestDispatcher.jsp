<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<html>
<head>
    <title>Welcome Page</title>
</head>
<body>

<%
    // STEP 6:
    // Get the value from request object
    String username = (String) request.getAttribute("user");
%>

<!-- STEP 7:
     Display the value -->
<h2>Welcome, <%= username %></h2>

</body>
</html>