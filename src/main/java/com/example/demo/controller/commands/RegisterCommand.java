package com.example.demo.controller.commands;

import com.example.demo.model.User;
import com.example.demo.model.UserDAO;
import com.example.demo.service.PasswordService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.SQLException;

public class RegisterCommand implements Command {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterCommand.class);

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String fullName = request.getParameter("fullName");

        // Валидация
        if (username == null || username.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {

            request.setAttribute("error", "Все поля обязательны для заполнения");
            return "/WEB-INF/views/register.jsp";
        }

        // Защита от XSS
        username = username.replaceAll("[<>\"'&]", "");
        email = email.replaceAll("[<>\"'&]", "");
        fullName = fullName != null ? fullName.replaceAll("[<>\"'&]", "") : "";

        // Проверка пароля
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Пароли не совпадают");
            return "/WEB-INF/views/register.jsp";
        }

        if (password.length() < 6) {
            request.setAttribute("error", "Пароль должен быть не менее 6 символов");
            return "/WEB-INF/views/register.jsp";
        }

        try {
            UserDAO userDAO = new UserDAO();

            // Проверка существования пользователя
            if (userDAO.userExists(username, email)) {
                request.setAttribute("error", "Пользователь с таким именем или email уже существует");
                return "/WEB-INF/views/register.jsp";
            }

            // Шифрование пароля (ЗАДАНИЕ 10)
            String passwordHash = PasswordService.hashPassword(password);

            // Создание пользователя
            User user = new User(username, email, passwordHash, fullName);

            // Сохранение в БД
            if (userDAO.saveUser(user)) {
                LOGGER.info("New user registered: {}", username);
                request.setAttribute("username", username);
                return "/WEB-INF/views/registerSuccess.jsp";
            } else {
                request.setAttribute("error", "Ошибка при регистрации");
                return "/WEB-INF/views/register.jsp";
            }

        } catch (SQLException e) {
            LOGGER.error("Database error during registration", e);
            request.setAttribute("error", "Ошибка базы данных");
            return "/WEB-INF/views/register.jsp";
        }
    }
}