package com.alp.guiswingorderwinalp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage; // IMPORTANTE: Esta línea faltaba si te daba error en Stage

/**
 * Realiza suma, multiplicación, resta y división. El resultado se muestra en el mismo TextField.
 * @param display El TextField donde se muestra el resultado y se introducen los números.
 * @return El resultado de la operación realizada entre num1 y num2.
 * 
 */
public class CalculatorController {
    @FXML private TextField display;
    private double num1 = 0;
    private String operator = "";
    private boolean start = true;

    @FXML
    private void onNumberClick(ActionEvent event) {
        if (start) {
            display.setText("");
            start = false;
        }
        String value = ((Button)event.getSource()).getText();
        display.setText(display.getText() + value);
    }

    @FXML
    private void onOperatorClick(ActionEvent event) {
        String value = ((Button)event.getSource()).getText();
        if (!display.getText().isEmpty()) {
            num1 = Double.parseDouble(display.getText());
            operator = value;
            start = true;
        }
    }

    @FXML
    private void onEqualClick() {
        if (operator.isEmpty() || display.getText().isEmpty()) return;
        double num2 = Double.parseDouble(display.getText());
        double result = 0;
        switch (operator) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/": result = (num2 != 0) ? num1 / num2 : 0; break;
        }
        display.setText(String.valueOf(result));
        operator = "";
        start = true;
    }

    @FXML
    private void onClearClick() {
        display.setText("");
        operator = "";
        start = true;
    }

    // Este método cierra la ventana al pulsar "Salir" o Ctrl+Q
    @FXML
    private void onCloseClick() {
        if (display != null && display.getScene() != null) {
            Stage stage = (Stage) display.getScene().getWindow();
            stage.close();
        }
    }
}