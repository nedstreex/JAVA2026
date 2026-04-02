<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.demo.model.Contact" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Телефонная книга</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <style>
    body { font-family: Arial; margin: 40px; }
    h1 { color: #333; }
    h2 { color: #666; }
    .form-group { margin: 20px 0; }
    input[type="text"] {
      padding: 10px;
      width: 200px;
      margin-right: 10px;
      border: 1px solid #ddd;
      border-radius: 4px;
    }
    button {
      padding: 10px 20px;
      background: #4CAF50;
      color: white;
      border: none;
      cursor: pointer;
      border-radius: 4px;
    }
    button:hover { background: #45a049; }
    table {
      border-collapse: collapse;
      width: 100%;
      margin-top: 20px;
    }
    th, td {
      border: 1px solid #ddd;
      padding: 8px;
      text-align: left;
    }
    th { background: #f2f2f2; }
    tr:nth-child(even) { background: #f9f9f9; }
    .success {
      color: green;
      margin: 10px 0;
      padding: 10px;
      background: #e8f5e8;
      border-radius: 4px;
    }
    .error {
      color: red;
      margin: 10px 0;
      padding: 10px;
      background: #ffebee;
      border-radius: 4px;
    }
  </style>
</head>
<body>
<h1>📞 Телефонная книга</h1>

<h2>Добавить новый контакт</h2>
<form method="post">
  <div class="form-group">
    <input type="text" name="name" placeholder="Имя" required>
    <input type="text" name="phone" placeholder="Телефон" required>
    <button type="submit">➕ Добавить</button>
  </div>
</form>

<% if (request.getAttribute("success") != null) { %>
<div class="success">✅ <%= request.getAttribute("success") %></div>
<% } %>

<% if (request.getAttribute("error") != null) { %>
<div class="error">❌ <%= request.getAttribute("error") %></div>
<% } %>

<h2>Список контактов</h2>
<table>
  <tr>
    <th>ID</th>
    <th>Имя</th>
    <th>Телефон</th>
  </tr>
  <%
    List<Contact> contacts = (List<Contact>) request.getAttribute("contacts");
    if (contacts != null && !contacts.isEmpty()) {
      for (Contact contact : contacts) {
  %>
  <tr>
    <td><%= contact.getId() %></td>
    <td><%= contact.getName() %></td>
    <td><%= contact.getPhone() %></td>
  </tr>
  <%
    }
  } else {
  %>
  <tr>
    <td colspan="3" style="text-align: center;">📭 Нет контактов</td>
  </tr>
  <% } %>
</table>

<br>
<a href="${pageContext.request.contextPath}/">← Вернуться на главную</a>
<script src="${pageContext.request.contextPath}/js/script.js"></script>
<script>
  document.addEventListener('DOMContentLoaded', function() {
    const phoneInput = document.querySelector('input[name="phone"]');
    if (phoneInput) {
      phoneInput.addEventListener('input', function() {
        formatPhone(this);
      });
    }

    const form = document.querySelector('form');
    if (form) {
      form.addEventListener('submit', function(e) {
        const name = document.querySelector('input[name="name"]').value;
        const phone = document.querySelector('input[name="phone"]').value;

        if (!validateName(name)) {
          alert('Имя должно содержать только буквы и пробелы');
          e.preventDefault();
          return false;
        }

        if (!validatePhone(phone)) {
          alert('Телефон содержит недопустимые символы');
          e.preventDefault();
          return false;
        }
      });
    }
  });
</script>
</body>
</html>
