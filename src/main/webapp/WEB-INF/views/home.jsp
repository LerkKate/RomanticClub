<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Игра Фильмологи</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css">
</head>
<body>
<div class="container">

    <!-- Блок с предысторией игры -->
    <div class="story">
        <p>Вы — команда настоящих кинолюбителей, объединённая общей страстью к мировому кинематографу.</p>
        <p>Сегодня вас ждёт увлекательное путешествие по страницам любимых фильмов, ярким сценам и незабываемым героям.</p>
        <p>Ваша задача — показать свои знания, сообразительность и командный дух, чтобы стать настоящими королями кино!</p>
        <p>Готовы проверить свои кинематографические знания и повеселиться от души? Тогда начнём!</p>
        <p>Пусть ваше кинематографическое приключение начинается!.</p>

    </div>
    <img src="${pageContext.request.contextPath}/images/1.jpg" alt="стартовая картинка" style="width:700px; height:550px;object-fit:cover;">

    <!-- Форма ввода имени игрока -->
    <form method="post" class="player-form">
        <label for="playerName">Введите имя команды:</label>
        <input type="text" id="playerName" name="playerName" required
               placeholder="Имя команды" class="form-input">

        <button type="submit" class="start-button">Начать игру</button>
    </form>
</div>
</body>
</html>
