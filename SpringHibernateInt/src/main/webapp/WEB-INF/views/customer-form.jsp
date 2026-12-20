<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<body>
    <h1>CRM</h1>
    <hr>
    <form:form action="saveCustomer" modelAttribute="theCustomer" method="post">
        <table>
            <form:hidden path="id" />
            <tr>
                <td>Enter First Name:</td>
                <td><form:input path="firstName" /></td>
            </tr>
            <tr>
                <td>Enter Last Name:</td>
                <td><form:input path="lastName" /></td>
            </tr>
            <tr>
                <td>Enter Email:</td>
                <td><form:input path="email" /></td>
            </tr>
            <tr>
                <td></td>
                <td><form:button value="submit">Submit</form:button></td>
            </tr>
        </table>
    </form:form>
</body>
</html>