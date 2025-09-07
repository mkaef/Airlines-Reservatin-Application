<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%>      
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Airport Form</title>
</head>
<body>
<div align="center">
<table>
<tr>
<td><a href="home">Home</a></td><td>|</td>
<td><a href="airportForm">Airport Form</a></td><td>|</td>
<td><a href="logout">Logout</a></td>
</tr>
</table>
<h1>Airport Form</h1>
<f:form action="saveAirport" modelAttribute="airport">
<table border="1">

   <tr>
        <td>AirportId:</td>
        <td><f:input type="text" path="airportId" name="airportId"
           value="${ap.getAirportId()}"/></td>
   </tr>
   
   <tr>
        <td>AirportCode:</td>
        <td><f:input type="text" path="airportCode" name="airportCode"
           value="${ap.getAirportCode()}"/></td>
   </tr>
   
   <tr>
        <td>AirportName:</td>
        <td><f:input type="text" path="airportName" name="airportName"
           value="${ap.getAirportName()}"/></td>
   </tr>
   
    <tr>
        <td>AirportCity:</td>
        <td><f:input type="text" path="airportCity" name="airportCity"
           value="${ap.getAirportCity()}"/></td>
   </tr>
          
   <tr>
         <td colspan="2" align="center"><input type="submit"
              value="Submit" /></td>    
     </tr>
   
</table>
</f:form>

<table border="1">
<tr>
     <td>Airport Id</td>
     <td>Airport Code</td>
     <td>Airport Name</td>
     <td>Airport City</td>
     <td colspan="2">Action</td>

</tr>
<c:forEach items="${airports}" var="ap">
    <tr>
        <td>${ap.getAirportId()}</td>
        <td>${ap.getAirportCode()}</td>
        <td>${ap.getAirportName()}</td>
        <td>${ap.getAirportCity()}</td>
           
         <td><a href="updateAirport?airportId=${ap.getAirportId()}">Update</a></td>
         <td><a href="deleteAirport?airportId=${ap.getAirportId()}">Delete</a></td>
        
    </tr>

</c:forEach>

</table>

</div>
</body>
</html>