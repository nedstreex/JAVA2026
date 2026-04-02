package com.example.demo.service;

import com.example.demo.model.CalculatorRequest;
import com.example.demo.model.CalculatorResponse;
import com.example.demo.exception.ValidationException;

public interface CalculatorService {
    CalculatorResponse multiplyByTwo(CalculatorRequest request) throws ValidationException;
}