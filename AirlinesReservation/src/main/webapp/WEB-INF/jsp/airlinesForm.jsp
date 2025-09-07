<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%> 
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>   
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Airlines Form</title>
</head>
<body>
<div align="center">

<table>
<tr>
<td><a href="home">Home</a></td><td>|</td>
<td><a href="airlinesForm">Airlines Form</a></td><td>|</td>
<td><a href="airportForm">Airport Form</a></td>
<sec:authorize access="isAuthenticated()">
<td>|</td>
<td><a href="logout">Logout</a></td>
</sec:authorize>
</tr>
</table>
<sec:authorize access="hasAuthority('Admin') || hasAuthority('User')">
<h1>Airlines Form</h1>
<f:form action="saveAirlines" modelAttribute="airlines">
<table border="1">
     <tr>
         <td>AirlinesId</td>
          <td><f:input type="text" path="airlinesId" name="airlinesId" 
                       value="${a.getAirlinesId()}"/></td>
     </tr>
     
     <tr>
         <td>AirlinesName:</td>
         <td><f:input type="text" path="airlinesName" name="airlinesName" 
              value="${a.getAirlinesName()}"/></td>
     </tr>
     
     <tr>
         <td>AirlinesCode:</td>
         <td><f:input type="text" path="airlinesCode" name="airlinesCode" 
              value="${a.getAirlinesCode()}"/></td>
     </tr>
     
     <tr>
         <td colspan="2" align="center"><input type="submit"
              value="Submit" /></td>    
     </tr>

</table>

</f:form>
</sec:authorize>
<table border="1">
<tr>
    <td>Airlines Id</td>
    <td>Airline Name</td>
    <td>Airlines Code</td>
    <td colspan="2">Action</td>
    
    
</tr>
<c:forEach items="${airlineses}" var="a">
<tr>
    <td>${a.getAirlinesId()}</td>
    <td>${a.getAirlinesName()}</td>
    <td>${a.getAirlinesCode()}</td>
<sec:authorize access="hasAuthority('Admin') || hasAuthority('User')">  
<td><a href="updateAirlines?airlinesId=${a.getAirlinesId()}">Update</a></td>
<td><a href="deleteAirlines?airlinesId=${a.getAirlinesId()}">Delete</a></td>
</sec:authorize>
</tr>
</c:forEach>
</table>
</div>
</body>
</html>