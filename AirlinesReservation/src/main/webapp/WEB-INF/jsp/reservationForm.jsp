<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Reservation Form</title>
</head>
<body>
<div align="center">
<table>
<tr>
<td><a href="home">Home</a></td><td>|</td>
<td><a href="passengerForm">Reservation Form</a></td><td>|</td>
<td><a href="logout">Logout</a></td>
</tr>
</table>
<h1>Reservation Form</h1>
<f:form action="saveReservation" modelAttribute="reservation">
<table>

<tr>
   <td>Number:</td>
   <td><f:input type="text" path="reservationNumber" value="${r.getReservationNumber()}"/></td>
</tr>

<tr>
   <td>PassengerId:</td>
   <td><f:input type="text" path="passenger" value="${r.getPassenger_passengerId()}"/></td>
</tr>

<tr>
   <td>FlightId:</td>
   <td><f:input type="text" path="flight" value="${r.getflightId()}"/></td>
</tr>

<tr>
   <td>CheckedBags:</td>
   <td><f:input type="number" path="checkedBags" value="${r.getCheckedBags()}"/></td>
</tr>

<tr>
     <td>CheckedIn:</td>
   <td>
       <f:radiobutton  path="checkedIn" value="Yes"/>Yes
       <f:radiobutton  path="checkedIn" value="No"/>No
   </td>
</tr>

     <tr>
         <td colspan="2" align="center"><input type="submit"
              value="Submit" /></td>    
     </tr>

</table>
</f:form>
</div>
<div align="center">
<h2>Reservation List</h2>
<table border="1">
<thead>

 <tr>
        <td>Number</td><td>PassengerId</td><td>FlightId</td><td>CheckedBags</td><td>CheckedIn</td>
        <td colspan="2">Action</td>
    </tr>

</thead>

<c:forEach items="${passengers}" var="rv">
<tr>
<td>${rv.getReservationNumber()}</td>
<td>${rv.getPassenger_passengerId()}</td>
<td>${rv.getflightId()}</td>
<td>${rv.getCheckedBags()}</td>
<td>${rv.getCheckedIn()}</td>


<td>
<a href="${pageContext.request.contextPath}/updateReservation?reservationNumber=${rv.getReservationNumber() }">Update</a>
<a href="${pageContext.request.contextPath}/deleteReservation?reservationNumber=${rv.getReservationNumber() }">Delete</a>
</td>

</tr>
</c:forEach>


</table>

</div>

</body>
</html>