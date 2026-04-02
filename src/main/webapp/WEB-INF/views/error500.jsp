<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>500 - Ошибка сервера</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    .error-container {
      text-align: center;
      padding: 60px 20px;
      max-width: 600px;
      margin: 40px auto;
      background: white;
      border-radius: 16px;
      box-shadow: 0 4px 20px rgba(0,0,0,0.08);
    }
    .error-code {
      font-size: 120px;
      color: #e74c3c;
      font-weight: 700;
      line-height: 1;
      margin-bottom: 20px;
    }
    .error-title {
      font-size: 32px;
      color: #2c3e50;
      margin-bottom: 15px;
    }
    .error-message {
      color: #7f8c8d;
      margin-bottom: 30px;
    }
    .details {
      background: #f8fafc;
      padding: 15px;
      border-radius: 8px;
      margin: 20px 0;
      font-family: monospace;
      text-align: left;
      border-left: 4px solid #e74c3c;
      color: #e74c3c;
      overflow-x: auto;
    }
  </style>
</head>
<body>
<div class="container">
  <div class="error-container fade-in">
    <div class="error-code">500</div>
    <h1 class="error-title">Ошибка сервера</h1>
    <p class="error-message">Извините, произошла внутренняя ошибка сервера. Мы уже работаем над её исправлением.</p>

    <% if (request.getAttribute("jakarta.servlet.error.exception") != null) { %>
    <div class="details">
      <strong>Детали ошибки:</strong><br>
      <%= request.getAttribute("jakarta.servlet.error.exception") %>
    </div>
    <% } %>

    <a href="${pageContext.request.contextPath}/" class="btn btn-primary">Вернуться на главную</a>
  </div>
</div>
</body>
</html>