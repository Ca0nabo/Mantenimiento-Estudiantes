<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student Maintenance</title>
</head>
<body>
    <center>
        <h1>Student Management</h1>
        <h2>
            <a href="${pageContext.request.contextPath}/students/new">Add New Student</a>
        </h2>
    </center>
    <div align="center">
        <table border="1" cellpadding="5">
            <caption><h2>List of Students</h2></caption>
            <tr>
                <th>Matricula</th>
                <th>Nombre</th>
                <th>Direccion</th>
                <th>Colegio</th>
                <th>Estado</th>
                <th>Actions</th>
            </tr>
            <c:forEach var="student" items="${studentList}">
                <tr>
                    <td><c:out value="${student.matricula}" /></td>
                    <td><c:out value="${student.nombre}" /></td>
                    <td><c:out value="${student.direccion}" /></td>
                    <td><c:out value="${student.colegio}" /></td>
                    <td><c:out value="${student.estado}" /></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/students/edit?matricula=<c:out value='${student.matricula}' />">Edit</a>
                        &nbsp;&nbsp;&nbsp;&nbsp;
                        <a href="${pageContext.request.contextPath}/students/delete?matricula=<c:out value='${student.matricula}' />">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>
