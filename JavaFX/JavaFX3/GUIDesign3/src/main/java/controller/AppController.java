package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;


public class AppController implements Initializable {
    @FXML
    private Button aktion;

    @FXML
    private RadioButton grossbuschstaben;

    @FXML
    private RadioButton loeschen;

    @FXML
    private TextField text;

    @FXML
    private RadioButton verdoppeln;

    @FXML
    void doAktion(ActionEvent event) {
        if (loeschen.isSelected()) {
            text.clear();
        }
        if (verdoppeln.isSelected()) {
            text.appendText(text.getText());
        }
        if (grossbuschstaben.isSelected()) {
            text.setText(text.getText().toUpperCase());
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
