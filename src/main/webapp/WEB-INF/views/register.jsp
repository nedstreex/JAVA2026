<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Регистрация</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <div class="header fade-in">
    <h1>📝 Регистрация</h1>
    <p>Создайте аккаунт</p>
  </div>

  <div class="card fade-in" style="max-width: 500px; margin: 0 auto;">
    <form action="${pageContext.request.contextPath}/auth/register" method="post">

      <% if (request.getAttribute("error") != null) { %>
      <div class="alert alert-error">
        <%= request.getAttribute("error") %>
      </div>
      <% } %>

      <div class="form-group">
        <label for="username">Имя пользователя *</label>
        <input type="text" id="username" name="username" required>
      </div>

      <div class="form-group">
        <label for="email">Email *</label>
        <input type="email" id="email" name="email" required>
      </div>

      <div class="form-group">
        <label for="fullName">Полное имя</label>
        <input type="text" id="fullName" name="fullName">
      </div>

      <div class="form-group">
        <label for="password">Пароль *</label>
        <input type="password" id="password" name="password" required>
        <small>Минимум 6 символов</small>
      </div>

      <div class="form-group">
        <label for="confirmPassword">Подтверждение пароля *</label>
        <input type="password" id="confirmPassword" name="confirmPassword" required>
      </div>

      <button type="submit" class="btn btn-primary">Зарегистрироваться</button>
    </form>

    <div style="margin-top: 20px; text-align: center;">
      <a href="${pageContext.request.contextPath}/auth/showLogin">Уже есть аккаунт? Войти</a>
    </div>
  </div>
</div>
</body>
</html>