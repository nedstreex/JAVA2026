package com.example.demo.controller.commands;

import com.example.demo.model.User;
import com.example.demo.model.UserDAO;
import com.example.demo.service.PasswordService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.SQLException;

public class LoginCommand implements Command {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoginCommand.class);

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {

            request.setAttribute("error", "Введите имя пользователя и пароль");
            return "/WEB-INF/views/login.jsp";
        }

        try {
            UserDAO userDAO = new UserDAO();
            User user = userDAO.findByUsername(username);

            if (user == null) {
                request.setAttribute("error", "Неверное имя пользователя или пароль");
                return "/WEB-INF/views/login.jsp";
            }

            // Проверка пароля (сравнение хэшей)
            if (PasswordService.checkPassword(password, user.getPasswordHash())) {
                // Успешная авторизация
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                session.setAttribute("username", user.getUsername());

                LOGGER.info("User logged in: {}", username);
                return "/WEB-INF/views/loginSuccess.jsp";
            } else {
                request.setAttribute("error", "Неверное имя пользователя или пароль");
                return "/WEB-INF/views/login.jsp";
            }

        } catch (SQLException e) {
            LOGGER.error("Database error during login", e);
            request.setAttribute("error", "Ошибка базы данных");
            return "/WEB-INF/views/login.jsp";
        }
    }
}