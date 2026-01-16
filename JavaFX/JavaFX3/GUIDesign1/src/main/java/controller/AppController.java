package controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;


import java.awt.event.KeyEvent;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;


public class AppController implements Initializable {

    @FXML
    private Button clear;

    @FXML
    private Button send;

    @FXML
    private TextField text1;

    @FXML
    private TextField text2;

    @FXML
    private TextField result;

    @FXML
    private ToggleGroup Text;

    @FXML
    private RadioButton text1und2;

    @FXML
    private RadioButton text2und1;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    @FXML
    void sendButton(ActionEvent event) {
        if (text1.getText().isEmpty() || text2.getText().isEmpty()) {
            result.setText("Wenigstens eines der Felder war leer!");
        }
        else if (text1und2.isSelected()) {
            result.setText("Result: " + text1.getText() + text2.getText());
        }
        else if (text2und1.isSelected()) {
            result.setText("Result: " + text2.getText() + text1.getText());
        }
    }
    @FXML
    void clearButton(ActionEvent event) {
        text1.clear();
        text2.clear();
        result.clear();
    }


}
