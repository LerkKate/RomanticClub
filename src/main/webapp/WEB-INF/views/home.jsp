<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Твое путешествие</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css">
</head>
<body>
<div class="container">
    <h1>Твое путешествие</h1>

    <!-- Блок с предысторией игры -->
    <div class="story">
        <p>Ты - прекрасная эльфийка, живущая в глубинах древнего леса, где солнечные лучи пробиваются сквозь листву.</p>
        <p>Твои серебристые волосы струятся по плечам, а глаза сияют как звезды в ночном небе. Ты - хранительница
            древних знаний, обладающая магической силой.</p>
        <p>Твои выборы в этом путешествии будут влиять на исход игры</p>
    </div>
    <img src="${pageContext.request.contextPath}/images/1.jpg" alt="стартовая картинка" width="204" height="192">

    <!-- Форма ввода имени игрока -->
    <form method="post" class="player-form">
        <label for="playerName">Введите свое имя:</label>
        <input type="text" id="playerName" name="playerName" required
               placeholder="Имя игрока" class="form-input">

        <button type="submit" class="start-button">Начать игру</button>
    </form>
</div>
</body>
</html>
