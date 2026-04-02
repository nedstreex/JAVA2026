package com.example.demo.controller;

import com.example.demo.controller.commands.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/auth/*")
public class FrontController extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(FrontController.class);
    private Map<String, Command> commands = new HashMap<>();

    @Override
    public void init() {
        LOGGER.info("FrontController инициализирован");

        // Регистрация команд
        commands.put("showRegister", new ShowRegisterCommand());
        commands.put("register", new RegisterCommand());
        commands.put("showLogin", new ShowLoginCommand());      // ЗАДАНИЕ 9
        commands.put("login", new LoginCommand());              // ЗАДАНИЕ 9
        commands.put("logout", new LogoutCommand());            // ЗАДАНИЕ 9
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();
        String commandName = getCommandName(path);

        LOGGER.debug("Processing request: path={}, command={}", path, commandName);

        Command command = commands.getOrDefault(commandName, new UnknownCommand());
        String view = command.execute(request, response);

        request.getRequestDispatcher(view).forward(request, response);
    }

    private String getCommandName(String path) {
        if (path == null || path.equals("/") || path.isEmpty()) {
            return "showLogin";
        }
        return path.substring(1);
    }
}