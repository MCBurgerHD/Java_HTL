package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;

public class MusterController implements Initializable {

    @FXML
    private Button buttonPrintHelloWorld;

    @FXML
    void printHelloWorld(ActionEvent event) {
        System.out.println("Hello World");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
