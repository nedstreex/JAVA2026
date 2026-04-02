<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Demo Project</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <div class="header fade-in">
        <h1>📚 Demo Project</h1>
        <p>Учебный проект с использованием Servlet, JSP, MySQL и современных технологий</p>
    </div>

    <div class="card fade-in">
        <h2>Меню заданий</h2>
        <div class="menu">
            <a href="calculator">🧮 Задание 1-2: Калькулятор</a>
            <a href="phonebook">📞 Задания 4-5: Телефонная книга</a>
            <a href="auth/showLogin">🔐 Задания 8-10: Вход / Регистрация</a>
        </div>
    </div>

    <div class="card fade-in">
        <h2>Информация о проекте</h2>
        <p>Проект демонстрирует:</p>
        <ul style="margin-left: 20px; line-height: 1.8;">
            <li>MVC архитектуру (Model-View-Controller)</li>
            <li>Работу с базой данных MySQL через JDBC</li>
            <li>Логирование Log4J2 в файл и консоль</li>
            <li>Красивые страницы ошибок 404 и 500</li>
            <li>Единый стиль CSS для всего сайта</li>
            <li>JavaScript валидацию и анимации</li>
        </ul>
    </div>

    <div class="footer">
        <p>&copy; 2026 Demo Project. Все права защищены.</p>
    </div>
</div>

<script src="${pageContext.request.contextPath}/js/script.js"></script>
</body>
</html>