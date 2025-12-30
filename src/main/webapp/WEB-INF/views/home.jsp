<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ваше путешествие</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css">
</head>
<body>
<div class="container">

    <!-- Блок с предысторией игры -->
    <div class="story">
        <p>Мир поглощен тенью — зло укрепляется, города страдают, а надежда угасает. Ваша миссия — объединиться,
            преодолеть все препятствия и вступить в битву за будущее. Вы — последняя надежда человечества.</p>
        <p>Вас ждут опасности, загадки и испытания. Только вместе вы сможете победить темные силы и вернуть свет в наш мир.</p>
        <p>Готовы ли вы принять вызов? Время неумолимо. Вперед, на борьбу со злом!</p>
        <p>Ваши выборы в этом путешествии будут влиять на исход игры</p>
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
