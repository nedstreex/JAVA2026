package com.example.demo.model;

public class CalculatorResponse {
    private final int originalNumber;
    private final int multipliedNumber;

    private CalculatorResponse(Builder builder) {
        this.originalNumber = builder.originalNumber;
        this.multipliedNumber = builder.multipliedNumber;
    }

    public int getOriginalNumber() { return originalNumber; }
    public int getMultipliedNumber() { return multipliedNumber; }

    public static class Builder {
        private int originalNumber;
        private int multipliedNumber;

        public Builder withOriginalNumber(int n) {
            this.originalNumber = n;
            return this;
        }

        public Builder withMultipliedNumber(int n) {
            this.multipliedNumber = n;
            return this;
        }

        public CalculatorResponse build() {
            return new CalculatorResponse(this);
        }
    }
}