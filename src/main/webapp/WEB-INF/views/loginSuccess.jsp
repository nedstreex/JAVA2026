<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Добро пожаловать</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <div class="header fade-in">
    <h1>👋 Добро пожаловать, ${sessionScope.username}!</h1>
    <p>Вы успешно вошли в систему</p>
  </div>

  <div class="card fade-in" style="text-align: center; max-width: 500px; margin: 0 auto;">
    <div style="font-size: 48px; margin-bottom: 20px;">✅</div>

    <h2>Вы авторизованы!</h2>

    <div class="menu" style="justify-content: center;">
      <a href="${pageContext.request.contextPath}/">🏠 На главную</a>
      <a href="${pageContext.request.contextPath}/auth/logout">🚪 Выйти</a>
    </div>
  </div>
</div>
</body>
</html>