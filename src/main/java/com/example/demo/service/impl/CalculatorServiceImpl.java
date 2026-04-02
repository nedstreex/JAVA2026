package com.example.demo.service.impl;

import com.example.demo.service.CalculatorService;
import com.example.demo.model.CalculatorRequest;
import com.example.demo.model.CalculatorResponse;
import com.example.demo.exception.ValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CalculatorServiceImpl implements CalculatorService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CalculatorServiceImpl.class);

    @Override
    public CalculatorResponse multiplyByTwo(CalculatorRequest request) throws ValidationException {
        LOGGER.debug("Умножение: {}", request.getNumber());

        if (request == null) {
            throw new ValidationException("ERR001", "Request is null");
        }

        int result = request.getNumber() * 2;
        LOGGER.info("{} * 2 = {}", request.getNumber(), result);

        return new CalculatorResponse.Builder()
                .withOriginalNumber(request.getNumber())
                .withMultipliedNumber(result)
                .build();
    }
}