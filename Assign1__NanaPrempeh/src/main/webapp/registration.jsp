<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Page</title>

<body>

<h1 class="title">Registration Page</h1>

<img class="banner" src="images/yourimage.png" alt="Banner">

<%
   
    Map<String, String> errors = (Map<String, String>) request.getAttribute("errors");
    if (errors == null) errors = new java.util.HashMap<>();

    String userName = request.getAttribute("userName") != null ? (String) request.getAttribute("userName") : "";
    String mobileNumber = request.getAttribute("mobileNumber") != null ? (String) request.getAttribute("mobileNumber") : "";
    String emailId = request.getAttribute("emailId") != null ? (String) request.getAttribute("emailId") : "";
%>

<form action="<%= request.getContextPath() %>/RegistrationServlet" method="post">
    <table class="regTable">
        <tr>
            <td class="label">UserName</td>
            <td><input class="inp" type="text" name="userName" value="<%= userName %>"></td>
            <td class="error"><%= errors.getOrDefault("userName", "") %></td>
        </tr>

        <tr>
            <td class="label">Password</td>
            <td><input class="inp" type="password" name="password"></td>
            <td class="error"><%= errors.getOrDefault("password", "") %></td>
        </tr>

        <tr>
            <td class="label">ReType Password</td>
            <td><input class="inp" type="password" name="retypePassword"></td>
            <td class="error"><%= errors.getOrDefault("retypePassword", "") %></td>
        </tr>

        <tr>
            <td class="label">Mobile Number</td>
            <td><input class="inp" type="text" name="mobileNumber" value="<%= mobileNumber %>"></td>
            <td class="error"><%= errors.getOrDefault("mobileNumber", "") %></td>
        </tr>

        <tr>
            <td class="label">Email Id</td>
            <td><input class="inp" type="text" name="emailId" value="<%= emailId %>"></td>
            <td class="error"><%= errors.getOrDefault("emailId", "") %></td>
        </tr>

        <tr>
            <td></td>
            <td><button class="btn" type="submit">Submit</button></td>
            <td class="success"><%= request.getAttribute("successMsg") != null ? request.getAttribute("successMsg") : "" %></td>
        </tr>
    </table>
</form>

</body>
</html>
