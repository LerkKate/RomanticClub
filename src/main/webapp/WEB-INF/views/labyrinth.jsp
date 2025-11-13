<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Твое путешествие</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css"/>
</head>
<body>

<h1>Твое путешествие</h1>
<div class="game-message">
    <p id="text" class="styled-text">
        ${sessionScope.gameState.message}
    </p>
</div>

<form method="post" action="/game" class="player-form">
    <h2>Осталось времени:
        <div id="timer">00:00:10</div>
    </h2>

    <c:if test="${sessionScope.showPicture}">
        <img src="${pageContext.request.contextPath}${sessionScope.pathImage}" alt="Лабиринт"
             style="max-width: 80%; height: auto;"/>
    </c:if>

    <input type="hidden" id="choice" name="choice" value=""/>
    <label for="answer">Введите ваш вариант:</label>
    <input type="text" id="answer" name="answer" required placeholder="вариант ответа" class="form-input"/>

    <button type="button" id="answerCheck">Проверить</button>
</form>

<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
<script src="https://cdn.jsdelivr.net/npm/easytimer.js/dist/easytimer.min.js"></script>

<script>

    let timer;

    document.addEventListener('DOMContentLoaded', () => {
        timer = new easytimer.Timer();

        // Обновление таймера на странице
        timer.addEventListener('secondsUpdated', () => {
            const timeString = timer.getTimeValues().toString(); // формат "mm:ss"
            document.getElementById('timer').textContent = timeString;
        });

        timer.addEventListener('targetAchieved', () => {
            Swal.fire('Время истекло!', '', 'warning').then(() => {
                document.getElementById('answer').setAttribute('hidden', 'true');
                window.location.href = "${pageContext.request.contextPath}/game";
            });
        });

        timer.start({countdown: true, startValues: {seconds: 10}});
    });

    // Обработчик кнопки "Проверить"
    document.getElementById('answerCheck').addEventListener('click', checkSpecificWord);

    function checkSpecificWord() {
        const inputValue = document.getElementById('answer').value.trim().toLowerCase();
        const targetWord = "${sessionScope.world}";

        console.log('Целевое слово:', targetWord); // для проверки в консоли
        console.log('Введенное слово:', inputValue);

        if (inputValue === targetWord) {
            document.getElementById('choice').value = "угадали";

            if (timer) {
                timer.stop();
            }

            Swal.fire({
                icon: 'success',
                title: "Вы угадали слово!",
                showConfirmButton: false,
                html: '<button id="continueBtn" class="btn">Продолжить путешествие</button>'
            }).then(() => {
                document.querySelector('.player-form').submit();
            });

            document.addEventListener('click', function (e) {
                if (e.target && e.target.id === 'continueBtn') {
                    window.location.href = "${pageContext.request.contextPath}/game"; // переход по URL
                }
            });
        } else {
            alert('Введите правильное слово.');
        }
    }
</script>

</body>
</html>