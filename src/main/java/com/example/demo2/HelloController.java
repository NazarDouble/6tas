package com.example.demo2;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;

public class HelloController {

    @FXML
    private TextField display;

    private final CalculatorLogic logic = new CalculatorLogic();
    private boolean startNewNumber = true;

    @FXML
    private void initialize() {
        display.setText("0");
    }

    @FXML
    private void handleNumber(ActionEvent event) {
        Button btn = (Button) event.getSource();
        String value;
        if (btn.getUserData() != null) {
            value = btn.getUserData().toString();
        } else {
            value = btn.getText(); // беремо текст кнопки
        }
        if (!value.matches("\\d+")) {
            return;
        }
        if (startNewNumber) {
            display.setText(value);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + value);
        }
    }


    @FXML
    private void handleOperator(ActionEvent event) {
        Button btn = (Button) event.getSource();
        String value = btn.getText();

        double current = Double.parseDouble(display.getText());

        if (logic.hasOperator()) {
            double result = logic.calculate(current);
            display.setText(format(result));
            logic.setFirst(result);
        } else {
            logic.setFirst(current);
        }

        logic.setOperator(value);
        startNewNumber = true;
    }

    @FXML
    private void handleEquals(ActionEvent event) {
        try {
            double result = logic.calculate(Double.parseDouble(display.getText()));
            display.setText(format(result));
            logic.reset();
            logic.setFirst(result);
            startNewNumber = true;
        } catch (ArithmeticException e) {
            display.setText("Error");
            logic.reset();
            startNewNumber = true;
        }
    }

    @FXML
    private void handleClear(ActionEvent event) {
        logic.reset();
        display.setText("0");
        startNewNumber = true;
    }

    private String format(double value) {
        return value == (long) value ? String.valueOf((long) value) : String.valueOf(value);
    }
}
