<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Твое путешествие</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css">
</head>
<body>
<h1>Твое путешествие</h1>
<div class="game-message">
    <p>${sessionScope.gameState.message}</p>
</div>

<!-- Проверяем условие -->
<form method="post" action="/game">
    <c:choose>
        <c:when test="${sessionScope.showChoice}">
            <!-- Доброта -->
            <input type="radio" id="option1" name="choice" value="Доброта" required>
            <label for="option1">Доброта</label><br/>

            <!-- Хитрость -->
            <input type="radio" id="option2" name="choice" value="Хитрость">
            <label for="option2">Хитрость</label><br/><br/>

            <input type="submit" value="Выбрать">

        </c:when>
        <c:when test="${!sessionScope.showChoice}">
            <a href="${pageContext.request.contextPath}/game">Продолжить путешествие</a>
        </c:when>
    </c:choose>
</form>
</body>
</html>