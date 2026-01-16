package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;


public class AppController implements Initializable {
    @FXML
    private Button clear;

    @FXML
    private TextField result;

    @FXML
    private Button swap;

    @FXML
    private TextField text1;

    @FXML
    private TextField text2;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    }

    @FXML
    void clearButton(ActionEvent event) {
        text1.clear();
        text2.clear();
    }

    @FXML
    void swapButton(ActionEvent event) {
        if (text1.getText().isEmpty() || text2.getText().isEmpty()) {
            result.setText("Both TextFields must be filled.");
        }
        String tempText = text1.getText();
        text1.setText(text2.getText());
        text2.setText(tempText);
    }
}
