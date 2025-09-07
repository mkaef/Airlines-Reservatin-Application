<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%>  
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Flight Form</title>
</head>
<!--  <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">-->
<body>
<div align="center">
<table>
<tr>
<td><a href="home">Home</a></td><td>|</td>
<td><a href="flightForm">Flight Form</a></td><td>|</td>
<td><a href="logout">Logout</a></td>
</tr>
</table>
<h1>Flight Form</h1>
<f:form action="saveFlight" modelAttribute="flight">

<table>
<tr>
    <td colspan="2" ><f:errors path="*" /></td>
</tr>
     <tr>
          <td>FlightId:</td>
          <td><f:input type="text" path="flightId" name="flightId" 
                       value="${f.getFlightId()}"/></td>
     </tr>
     
     <tr>
          <td>FlightNumber:</td>
          <td><f:input type="text" path="flightNumber" name="flightNumber" 
                       value="${f.getFlightNumber()}"/></td>
     </tr>
       
    <tr>
          <td>AirlinesId:</td>
          <td><f:input type="text" path="flightAirlines" name="flightAirlines" 
                       value="${f.getFlightAirlines()}"/></td>
     </tr>
     
     <tr>
          <td>SeatsBooked:</td>
          <td><f:input type="text" path="flightSeatsBooked" name="flightSeatsBooked" 
                       value="${f.getFlightSeatsBooked()}"/></td>
     </tr>
     
    
     <tr>
          <td>DepartureCity</td>
          <td><f:input type="text" path="flightDepartureCity" name="flightDepartureCity" 
                       value="${f.getDepartureCity()}"/></td>
     </tr>
     
     
     
      <tr>
          <td>ArrivalCity</td>
          <td><f:input type="text" path="flightArrivalCity" name="flightArrivalCity" 
                       value="${f.getArrivalCity()}"/></td>
     </tr>
     
     <tr>
          <td>DepartureDate:</td>
          <td><f:input type="date"  path="flightDepartureDate" name="flightDepartureDate" 
                     value="${bt.getDepartureDate()}"/></td>
    </tr>
    
    <tr>
          <td>DepartureTime:</td>
          <td><f:input type="time"  path="flightDepartureTime" name="flightDepartureTime" 
                     value="${bt.getDepartureTime()}"/></td>
    </tr>
    
    <tr>
          <td>ArrivalDate:</td>
          <td><f:input type="date"  path="flightArrivalDate" name="flightArrivalDate" 
                     value="${bt.getArrivalDate()}"/></td>
    </tr>
    
    <tr>
         <td>ArrivalTime:</td>
         <td><f:input type="time"  path="flightArrivalTime" name="flightArrivalTime" 
                     value="${bt.getArrivalTime()}"/></td>
    </tr>
    
    <tr>
          <td>Capacity</td>
          <td><f:input type="text" path="flightCapacity" name="flightCapacity" 
                       value="${f.getCapacity()}"/></td>
     </tr>
     
     <tr>
          <td>FlightPrice</td>
          <td><f:input type="text" path="flightPrice" name="flightPrice" 
                       value="${f.getFlightPrice()}"/></td>
     </tr>
     
     
     
     <tr>
         <td colspan="2" align="center"><input type="submit"
              value="Submit" /></td>    
     </tr>

</table>
</f:form>
<table border="1">
<tr>
    <td>Flight Id</td>
    <td>FlightNumber</td>
    <td>AirlinesId</td> 
    <td>SeatsBooked</td>
    <td>DepartureCity</td>
    <td>ArrivalCity</td>
    <td>DepartureDate</td>
    <td>DepartureTime</td>
    <td>ArrivalDate</td>
    <td>ArrivalTime</td>
    <td>Capacity</td>
    <td>FlightPrice</td>
    <td colspan="2">Action</td>
    
</tr>
<c:forEach items="${flights}" var="f">
<tr>
    <td>${f.getFlightId()}</td>
    <td>${f.getFlightNumber()}</td>
    <td>${f.getFlightAirlines()}</td>
    <td>${f.getFlightSeatsBooked()}</td>
    <td>${f.getFlightDepartureCity()}</td>
    <td>${f.getFlightArrivalCity()}</td>
    <td>${f.getFlightDepartureDate()}</td>
    <td>${f.getFlightDepartureTime()}</td>
    <td>${f.getFlightArrivalDate()}</td>
    <td>${f.getFlightArrivalTime()}</td>
    <td>${f.getFlightCapacity()}</td>
    <td>${f.getFlightPrice()}</td>
     
<td><a href="updateFlight?flightId=${f.getFlightId()}">Update</a></td>
<td><a href="deleteFlight?flightId=${f.getFlightId()}">Delete</a></td>
</tr>
</c:forEach>    

</table>
</div>
</body>
</html>