<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Регистрация успешна</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <div class="header fade-in">
        <h1>✅ Регистрация успешна!</h1>
    </div>

    <div class="card fade-in" style="text-align: center; max-width: 500px; margin: 0 auto;">
        <div style="font-size: 48px; margin-bottom: 20px;">🎉</div>
        <h2>Добро пожаловать, <%= request.getAttribute("username") %>!</h2>
        <p>Ваш аккаунт успешно создан.</p>
        <a href="${pageContext.request.contextPath}/auth/showLogin" class="btn btn-primary">Войти</a>
    </div>
</div>
</body>
</html>