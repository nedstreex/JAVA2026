<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Выход из системы</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <div class="header fade-in">
    <h1>👋 До свидания!</h1>
    <p>Вы успешно вышли из системы</p>
  </div>

  <div class="card fade-in" style="text-align: center; max-width: 500px; margin: 0 auto;">
    <div class="menu" style="justify-content: center;">
      <a href="${pageContext.request.contextPath}/">🏠 На главную</a>
      <a href="${pageContext.request.contextPath}/auth/showLogin">🔐 Войти снова</a>
    </div>
  </div>
</div>
</body>
</html>