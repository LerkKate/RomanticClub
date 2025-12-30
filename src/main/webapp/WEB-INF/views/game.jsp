<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ваша тренировка</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css">
    <%--    <script src="https://cdn.jsdelivr.net/npm/easytimer.js/dist/easytimer.min.js"></script>--%>
</head>
<body>
<h1>Ваша тренировка</h1>

<div class="game-message">
    <%--    <p>class="styled-text" ${sessionScope.gameState.message}</p>--%>
    <p id="text" class="styled-text">
        ${sessionScope.gameState.message}
    </p>
</div>

<!-- Проверяем условие -->
<form method="post" action="/game">
    <c:choose>
        <c:when test="${sessionScope.showChoice}">
            <!-- Таймер  -->
            <h2>Осталось времени:
                <div id="timer">00:00:45</div>
            </h2>
            <!-- Доброта -->
            <input type="radio" id="option1" name="choice" value="Доброта" required>
            <label for="option1">Сила Вола</label><br/>

            <!-- Хитрость -->
            <input type="radio" id="option2" name="choice" value="Хитрость">
            <label id="label2" for="option2">Ловкость</label><br/><br/>

            <input type="submit" value="Выбрать">

        </c:when>
        <c:when test="${!sessionScope.showChoice}">
            <a href="${pageContext.request.contextPath}/game">Продолжить путешествие</a>
        </c:when>
    </c:choose>

    <c:if test="${sessionScope.showPicture}">
        <img src="${pageContext.request.contextPath}${sessionScope.pathImage}" alt="Знакомство"
             style="width:700px; height:550px;object-fit:cover;">
    </c:if>

</form>
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
<script src="https://cdn.jsdelivr.net/npm/easytimer.js/dist/easytimer.min.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', () => {
        const timerDisplay = document.getElementById('timer');

        const timer = new easytimer.Timer();

        timer.addEventListener('secondsUpdated', () => {
            const timeString = timer.getTimeValues().toString(); // формат "mm:ss"
            timerDisplay.textContent = timeString;
        });

        timer.addEventListener('targetAchieved', () => {
            Swal.fire('Время истекло!', '', 'warning');
            document.getElementById('option2').setAttribute("hidden", "true");
            document.getElementById('label2').textContent = "";
        });

        // Запускаем отсчет с 45 секунд
        timer.start({countdown: true, startValues: {seconds: 45}});
    });

</script>
<script>
    const p = document.getElementById('text');
    p.innerHTML = p.innerText.replace(/([.!?])\s*/g, '$1<br>');
</script>
</body>
</html>