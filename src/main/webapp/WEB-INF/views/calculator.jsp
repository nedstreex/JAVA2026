<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Калькулятор</title>
    <style>
        body { font-family: Arial; margin: 40px; }
        input, button { padding: 10px; margin: 10px 0; }
        .result { background: #f5f5f5; padding: 20px; border-radius: 5px; }
        .error { color: red; }
    </style>
</head>
<body>
<h1>Задание 2: Калькулятор</h1>

<form method="post">
    <input type="text" name="number" placeholder="Введите число" required>
    <button type="submit">Умножить на 2</button>
</form>

<% if (request.getAttribute("error") != null) { %>
<div class="error">${error}</div>
<% } %>

<% if (request.getAttribute("result") != null) {
    com.example.demo.model.CalculatorResponse result =
            (com.example.demo.model.CalculatorResponse) request.getAttribute("result"); %>
<div class="result">
    <h3>Результат:</h3>
    <p><%= result.getOriginalNumber() %> × 2 = <strong><%= result.getMultipliedNumber() %></strong></p>
</div>
<% } %>

<a href="${pageContext.request.contextPath}/">← На главную</a>
</body>
</html>