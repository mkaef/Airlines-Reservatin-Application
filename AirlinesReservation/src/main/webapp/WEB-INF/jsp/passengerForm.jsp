<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Passenger Form</title>
</head>
<body>
<div align="center">
<table>
<tr>
<td><a href="home">Home</a></td><td>|</td>
<td><a href="passengerForm">Passenger Form</a></td><td>|</td>
<td><a href="logout">Logout</a></td>
</tr>
</table>
<h1>Passenger Form</h1>
<f:form action="savePassenger" modelAttribute="passenger">
<table>

<tr>
     <td>PassengerId:</td>
     <td><f:input  path="passengerId" value="${p.getPassengerId()}" /></td>
</tr>

<tr>
   <td>FirstName:</td>
   <td><f:input type="text" path="passengerFirstName" value="${p.getPassengerFirstName()}"/></td>
</tr>

<tr>
   <td>LastName:</td>
   <td><f:input type="text" path="passengerLastName" value="${p.getPassengerLastName()}"/></td>
</tr>
   
<tr>
   <td>Email:</td>
   <td><f:input type="text" path="passengerEmail" value="${p.getPassengerEmail()}"/></td>
</tr>
   
    
   
 <tr>
   <td>PhoneNo:</td>
   <td><f:input type="text" path="passengerPhoneNo" value="${p.getPassengerPhoneNo()}"/></td>
</tr>
   
  <tr>
     <td>Gender:</td>
    <!-- 
   <td>
       <f:radiobutton  path="passengerGender" value="Male"/>Male
       <f:radiobutton  path="passengerGender" value="Female"/>Female
   </td>
   --> 
<c:forEach items="${genders}" var="g">
<c:choose>
<c:when test="${selectedGender==g}">
 <f:radiobutton   path="gender" name="gender"  value="${g}" label="${g}" checked="true"/>
</c:when>
<c:otherwise>
 <f:radiobutton   path="gender" name="gender"  value="${g}" label="${g}" />
</c:otherwise>
</c:choose>
</c:forEach>

</tr>

    <tr>
        <td>DOB:</td>
        <td><input type="date" name="passengerDOB"  
                        value="${p.getPassengerDOB()}"/></td>
    </tr>
     
   <tr>
        <td colspan="2">Address:</td>
   </tr>
    
 <tr>
     <td>AddressLine1:</td>
     <td>
     <f:input path="passengerAddress" value="${p.getPassengerAddress().getAddressLine1()}"/>
    </td>
</tr>
     
    
    <tr>
       <td>AddressLine2:</td>
       <td>
       <f:input path="passengerAddress.addressLine2" value="${p.getPassengerAddress().getAddressLine2()}"/>
       </td>
     </tr> 
     
    <tr>
    <td>City:</td>
     <td>
     <f:input path="passengerAddress.city" value="${p.getPassengerAddress().getCity()}"/>
     </td>
     </tr> 
     
     
     <tr>
    <td>State:</td>
     <td>
     <f:input path="passengerAddress.state" value="${p.getPassengerAddress().getState()}"/>
     </td>
     </tr>
     
    <tr>
    <td>Country:</td>
     <td>
     <f:input path="passengerAddress.country" value="${p.getPassengerAddress().getCountry()}"/>
     </td>
     </tr>
     
     <tr>
    <td>ZipCode:</td>
     <td>
     <f:input path="passengerAddress.zipcode" value="${p.getPassengerAddress().getZipCode()}"/>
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
<h2>Passenger List</h2>
<table border="1">
<thead>
    <tr>
        <td>PassengerId</td><td>FirstName</td><td>LastName</td><td>Email</td><td>PhoneNo</td>
        <td>Gender</td><td>DOB</td><td>Address</td>
        <td colspan="2">Action</td>
    </tr>
</thead>

<c:forEach items="${passengers}" var="ps">
<tr>
<td>${ps.getPassengerId()}</td>
<td>${ps.getPassengerFirstName()}</td>
<td>${ps.getPassengerLastName()}</td>
<td>${ps.getPassengerEmail()}</td>
<td>${ps.getPassengerPhoneNo()}</td>
<td>${ps.getPassengerGender()}</td>
<td>${ps.getPassengerDOB()}</td>
<td>${ps.getPassengerAddress().getCity()}${ps.getPassengerAddress().getState()}
  </td>

<td>
<a href="${pageContext.request.contextPath}/updatePassenger?passengerId=${ps.getPassengerId() }">Update</a>
<a href="${pageContext.request.contextPath}/deletePassenger?passengerId=${ps.getPassengerId() }">Delete</a>
</td>

</tr>
</c:forEach>

</table>

</div>
</body>
</html>