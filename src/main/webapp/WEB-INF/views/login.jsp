<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Вход в систему</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <div class="header fade-in">
    <h1>🔐 Вход в систему</h1>
    <p>Введите ваши учетные данные</p>
  </div>

  <div class="card fade-in" style="max-width: 500px; margin: 0 auto;">
    <form action="${pageContext.request.contextPath}/auth/login" method="post">

      <% if (request.getAttribute("error") != null) { %>
      <div class="alert alert-error">
        <%= request.getAttribute("error") %>
      </div>
      <% } %>

      <div class="form-group">
        <label for="username">Имя пользователя</label>
        <input type="text" id="username" name="username" required>
      </div>

      <div class="form-group">
        <label for="password">Пароль</label>
        <input type="password" id="password" name="password" required>
      </div>

      <button type="submit" class="btn btn-primary">Войти</button>
    </form>

    <div style="margin-top: 20px; text-align: center;">
      <a href="${pageContext.request.contextPath}/auth/showRegister">Нет аккаунта? Зарегистрироваться</a>
    </div>
  </div>
</div>
</body>
</html>