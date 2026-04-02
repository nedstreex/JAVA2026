package com.example.demo.controller;

import com.example.demo.service.CalculatorService;
import com.example.demo.service.impl.CalculatorServiceImpl;
import com.example.demo.model.CalculatorRequest;
import com.example.demo.exception.ValidationException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;

@WebServlet("/calculator")
public class CalculatorServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(CalculatorServlet.class);
    private CalculatorService calculatorService;

    @Override
    public void init() {
        calculatorService = new CalculatorServiceImpl();
        LOGGER.info("CalculatorServlet инициализирован");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/calculator.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String numberParam = request.getParameter("number");

            if (numberParam == null || numberParam.trim().isEmpty()) {
                throw new ValidationException("ERR002", "Введите число");
            }

            int number = Integer.parseInt(numberParam);

            CalculatorRequest calcRequest = new CalculatorRequest.Builder()
                    .withNumber(number)
                    .build();

            com.example.demo.model.CalculatorResponse calcResponse = calculatorService.multiplyByTwo(calcRequest);
            request.setAttribute("result", calcResponse);

        } catch (NumberFormatException e) {
            LOGGER.error("Неверный формат", e);
            request.setAttribute("error", "Введите корректное число");
        } catch (ValidationException e) {
            LOGGER.error("Ошибка: {}", e.getMessage());
            request.setAttribute("error", e.getMessage());
        }

        request.getRequestDispatcher("/WEB-INF/views/calculator.jsp").forward(request, response);
    }
}