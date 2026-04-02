package com.example.demo.controller;

import com.example.demo.dao.ContactDAO;
import com.example.demo.model.Contact;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/phonebook")
public class PhonebookServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(PhonebookServlet.class);
    private ContactDAO contactDAO;

    @Override
    public void init() {
        contactDAO = new ContactDAO();
        LOGGER.info("PhonebookServlet инициализирован");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Contact> contacts = contactDAO.getAllContacts();
            request.setAttribute("contacts", contacts);
        } catch (SQLException e) {
            LOGGER.error("Ошибка получения контактов", e);
            request.setAttribute("error", "Ошибка базы данных");
        }

        request.getRequestDispatcher("/WEB-INF/views/phonebook.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");

        // Защита от XSS
        if (name != null) name = name.replaceAll("[<>\"'&]", "");
        if (phone != null) phone = phone.replaceAll("[<>\"'&]", "");

        if (name == null || name.trim().isEmpty() || phone == null || phone.trim().isEmpty()) {
            request.setAttribute("error", "Заполните все поля");
            doGet(request, response);
            return;
        }

        try {
            Contact contact = new Contact(name, phone);
            contactDAO.addContact(contact);

            LOGGER.info("Добавлен контакт: {} - {}", name, phone);

            List<Contact> contacts = contactDAO.getAllContacts();
            request.setAttribute("contacts", contacts);
            request.setAttribute("success", "Контакт добавлен!");

        } catch (SQLException e) {
            LOGGER.error("Ошибка добавления контакта", e);
            request.setAttribute("error", "Ошибка базы данных");
        }

        request.getRequestDispatcher("/WEB-INF/views/phonebook.jsp")
                .forward(request, response);
    }
}