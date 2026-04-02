package com.example.demo.model;

public class CalculatorRequest {
    private final int number;

    private CalculatorRequest(Builder builder) {
        this.number = builder.number;
    }

    public int getNumber() { return number; }

    public static class Builder {
        private int number;

        public Builder withNumber(int number) {
            this.number = number;
            return this;
        }

        public CalculatorRequest build() {
            return new CalculatorRequest(this);
        }
    }
}