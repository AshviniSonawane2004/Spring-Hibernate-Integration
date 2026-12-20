<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<body>
    <button value="addCustomer" onclick="window.location.href='showForm'">Add Customer</button>
    <br><br>
    Customer Details:
    <hr>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Email</th>
            <th>Edit</th>
            <th>Delete</th>
        </tr>
        <c:forEach var="temp" items="${theCustList}">
            <c:url var="updateCustomer" value="/customer/updateCustomer">
                <c:param name="id" value="${temp.id}" />
            </c:url>
            <c:url var="deleteCustomer" value="/customer/deleteCustomer">
                <c:param name="id" value="${temp.id}" />
            </c:url>
            <tr>
                <td>${temp.id}</td>
                <td>${temp.firstName}</td>
                <td>${temp.lastName}</td>
                <td>${temp.email}</td>
                <td><a href="${updateCustomer}">Edit</a></td>
                <td><a href="${deleteCustomer}">Delete</a></td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>