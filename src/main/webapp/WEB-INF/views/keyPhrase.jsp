<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Ваша тренировка</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css"/>

</head>
<body>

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
                var options = document.querySelectorAll('input[name="answer"]');
                var correctIndex = -1;
                for (var i = 0; i < options.length; i++) {
                    options[i].setAttribute('hidden', 'true');
                }

                window.location.href = "${pageContext.request.contextPath}/game";
            });
        });

        timer.start({countdown: true, startValues: {seconds: 60}});
    });

    window.onload = function () {
        startTimer();
        document.getElementById('continueBtn').disabled = true;
    };
</script>
<h2>Выберите правильную фразу</h2>
<h2>Осталось времени:
    <div id="timer">00:01:00</div>
</h2>

<form method="post" action="/game" class="player-form" id="questionForm">
    <input type="hidden" id="choice" name="choice" value=""/>

    <c:if test="${sessionScope.showPicture}">
        <img src="${pageContext.request.contextPath}${sessionScope.pathImage}" alt="Фразы"
             style="max-width: 80%; height: auto;"/>
    </c:if>

    <c:forEach var="variant" items="${variants}">
        <label>
            <input type="radio" name="answer" value="${variant.index}"/>
                ${variant.text}
        </label><br/>
    </c:forEach>
</form>

<c:if test="${not empty param.answer}">
    <c:set var="userAnswer" value="${param.answer}"/>
    <c:set var="correctIndex" value="${sessionScope.correctIndex}"/>

    <c:choose>
        <c:when test="${userAnswer == correctIndex}">
            <p style="color: green;">Правильно!</p>
        </c:when>
        <c:otherwise>
            <p style="color: red;">Неправильно. Правильный ответ: вариант с индексом ${correctIndex}.</p>
        </c:otherwise>
    </c:choose>
</c:if>
</form>
<br/>
<button type="button" id="checkBtn" onclick="checkAnswer()">Проверить</button>
<script>
    function checkAnswer() {
// Находим правильный вариант из data-correct="true"
        var options = document.querySelectorAll('input[name="answer"]');
        var correctIndex = -1;
        for (var i = 0; i < options.length; i++) {
            console.log('options[i].value: ', options[i].value); // для проверки в консоли
            if (options[i].value === "1") {
                correctIndex = i;
                break;
            }
        }

// Проверяем выбранный ответ
        var selectedIdx = -1;
        for (var i = 0; i < options.length; i++) {
            if (options[i].checked) {
                selectedIdx = i;
                break;
            }
        }

        if (selectedIdx === -1) {
            alert('Выберите один вариант!');
            return;
        }

        if (selectedIdx === correctIndex) {
            document.getElementById('choice').value = "угадали";
            Swal.fire({
                icon: 'success',
                title: "Вы угадали слово!",
                showConfirmButton: false,
                html: '<button id = "continueBtn" class = "btn" > Продолжить путешествие </button>'
            }).then(() => {
                document.querySelector('.player-form').submit();
            });
            document.getElementById('continueBtn').disabled = false;
            document.addEventListener('click', function (e) {
                if (e.target && e.target.id === 'continueBtn') {
                    window.location.href = "${pageContext.request.contextPath}/game"; // переход по URL
                }
            });


            if (timer) {
                timer.stop();
            }
        } else {
            alert('Некорректный ответ. Попробуйте еще раз.');
        }
    }
</script>
</body>
</html>