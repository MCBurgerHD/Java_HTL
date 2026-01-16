package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.ResourceBundle;

import javafx.scene.control.*;
import logger.LogEntry;


public class AppController implements Initializable {

    @FXML
    private Button button;

    @FXML
    private CheckBox checkBox;

    @FXML
    private Button clear;

    @FXML
    private ListView<String> listView;

    @FXML
    private ToggleGroup option;

    @FXML
    private RadioButton rbOption1;

    @FXML
    private RadioButton rbOption2;

    @FXML
    private RadioButton rbOption3;

    @FXML
    void btnClear(ActionEvent event) {
        listView.getItems().clear();
    }

    @FXML
    void buttonAction(ActionEvent event) {
        LocalDateTime date = LocalDateTime.now();
        LogEntry le = new LogEntry(date,"Button pressed");
        listView.getItems().add(le.toString());
    }

    @FXML
    void check(ActionEvent event) {
        LocalDateTime date = LocalDateTime.now();
        LogEntry le = new LogEntry(date,"CheckBox checked");
        listView.getItems().add(le.toString());
    }

    @FXML
    void o1(ActionEvent event) {
        LocalDateTime date = LocalDateTime.now();
        LogEntry le = new LogEntry(date,"Option 1 selected");
        listView.getItems().add(le.toString());
    }

    @FXML
    void o2(ActionEvent event) {
            LocalDateTime date = LocalDateTime.now();
            LogEntry le = new LogEntry(date,"Option 2 selected");
            listView.getItems().add(le.toString());
    }

    @FXML
    void o3(ActionEvent event) {
            LocalDateTime date = LocalDateTime.now();
            LogEntry le = new LogEntry(date,"Option 3 selected");
            listView.getItems().add(le.toString());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
