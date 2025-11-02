<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student Form</title>
</head>
<body>
    <center>
        <h1>Student Management</h1>
        <h2>
            <c:if test="${student != null}">
                Edit Student
            </c:if>
            <c:if test="${student == null}">
                Add New Student
            </c:if>
        </h2>
    </center>
    <div align="center">
        <c:if test="${student != null}">
            <form action="${pageContext.request.contextPath}/students/update" method="post">
        </c:if>
        <c:if test="${student == null}">
            <form action="${pageContext.request.contextPath}/students/insert" method="post">
        </c:if>
        <table border="1" cellpadding="5">
            <tr>
                <th>Matricula:</th>
                <td>
                    <input type="text" name="matricula" size="45"
                        value="<c:out value='${student.matricula}' />"
                        <c:if test="${student != null}">readonly</c:if>
                    />
                </td>
            </tr>
            <tr>
                <th>Nombre:</th>
                <td>
                    <input type="text" name="nombre" size="45"
                        value="<c:out value='${student.nombre}' />"
                    />
                </td>
            </tr>
            <tr>
                <th>Direccion:</th>
                <td>
                    <input type="text" name="direccion" size="45"
                        value="<c:out value='${student.direccion}' />"
                    />
                </td>
            </tr>
            <tr>
                <th>Colegio:</th>
                <td>
                    <input type="text" name="colegio" size="45"
                        value="<c:out value='${student.colegio}' />"
                    />
                </td>
            </tr>
            <tr>
                <th>Estado:</th>
                <td>
                    <select name="estado">
                        <option value="Activo" <c:if test="${student.estado == 'Activo'}">selected</c:if>>Activo</option>
                        <option value="Inactivo" <c:if test="${student.estado == 'Inactivo'}">selected</c:if>>Inactivo</option>
                    </select>
                </td>
            </tr>
            <tr>
                <td colspan="2" align="center">
                    <input type="submit" value="Save" />
                </td>
            </tr>
        </table>
        </form>
    </div>
</body>
</html>
