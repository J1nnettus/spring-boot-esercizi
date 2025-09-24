package com.example.math2.service;

import org.springframework.stereotype.Service;

@Service
public class MathService {


    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisione per zero no.");
        }
        return a / b;
    }
}