package com.example.demo2;


public class CalculatorLogic {

    private double first = 0;
    private String operator = null;

    public void reset() {
        first = 0;
        operator = null;
    }

    public boolean hasOperator() {
        return operator != null;
    }

    public void setFirst(double value) {
        this.first = value;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public double calculate(double second) {
        if (operator == null) return second;

        return switch (operator) {
            case "+" -> first + second;
            case "-" -> first - second;
            case "*" -> first * second;
            case "/" -> {
                if (second == 0) throw new ArithmeticException();
                yield  first / second;
            }
            default -> second;
        };
    }
}
