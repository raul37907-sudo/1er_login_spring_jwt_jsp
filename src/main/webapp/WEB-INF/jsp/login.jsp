<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2>Inicie sesión</h2>

    <form action="/auth/login" method="post">
        <label for="mail">Correo:</label>
        <input type="text" name="mail" id="mail" required />
        <br/>

        <label for="password">Contraseña:</label>
        <input type="password" name="password" id="password" required />
        <br/>

        <button type="submit">Login</button>
    </form>

    <!-- Mostrar mensaje de error si existe -->
    <c:if test="${not empty error}">
        <p style="color:red">${error}</p>
    </c:if>

    <!-- Mostrar mensaje de éxito si existe -->
    <c:if test="${not empty success}">
        <p style="color:green">${success}</p>
    </c:if>
</body>
</html>
