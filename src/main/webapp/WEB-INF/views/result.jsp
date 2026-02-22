<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Результат игры</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css">
</head>
<body>
<div class="container">
    <!-- Заголовок с результатом (победа/поражение) -->
    <h1 class="result-title">

    </h1>

    <!-- Сообщение с итогом игры -->
    <c:choose>
        <c:when test="${sessionScope.pathOfKidness}">
            <div class="result-message">
                <p>Вы шли по пути воображения </p>
                <img src="${pageContext.request.contextPath}/images/3.jpg" alt="стартовая картинка" style="width:700px; height:550px;object-fit:cover;">
            </div>
        </c:when>
        <c:when test="${!sessionScope.pathOfKidness}">
            <div class="result-message">
                <p>Вы шли по пути реальности </p>
                <img src="${pageContext.request.contextPath}/images/2.jpg" alt="стартовая картинка" style="width:700px; height:550px;object-fit:cover;">
            </div>
        </c:when>
    </c:choose>

    <!-- Статистика игрока -->
    <div class="player-stats">
        <p>Игрок: <span class="highlight">${sessionScope.name}</span></p>
    </div>

    <!-- Кнопка для новой игры -->
    <form method="post" class="restart-form">
        <button type="submit" name="choice" value="restart" class="restart-button">
            Играть снова
        </button>
    </form>
</div>
</body>
</html>
