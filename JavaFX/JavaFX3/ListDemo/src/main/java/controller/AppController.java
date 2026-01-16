package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.Collections;
import java.util.ResourceBundle;

import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;


public class AppController implements Initializable {


    @FXML
    private Button btnAdd;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnDelete;

    @FXML
    private TextField textField;

    @FXML
    private ListView<String> listView;

    @FXML
    private Button shuffleButton;

    @FXML
    private Button btnSort;

    @FXML
    void add(ActionEvent event) {
        if (!textField.getText().equals("")) {
            listView.getItems().add(textField.getText());
            textField.clear();
        }
    }

    @FXML
    void clear(ActionEvent event) {
        listView.getItems().clear();
        textField.clear();
    }

    @FXML
    void delete(ActionEvent event) {
        int selectedIndex = listView.getSelectionModel().getSelectedIndex();
        if (listView.getSelectionModel().isSelected(selectedIndex)){
            listView.getItems().remove(selectedIndex);
        }
    }

    @FXML
    void shuffle(ActionEvent event) {
        Collections.shuffle(listView.getItems());
    }

    @FXML
    void sort(ActionEvent event) {
        Collections.sort(listView.getItems());
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        textField.setOnAction(event -> {
                add(event);
        });
    }
}
