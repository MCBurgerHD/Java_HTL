package controller;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;

import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SelectionMode;
import javafx.scene.input.MouseEvent;


public class AppController implements Initializable {


    @FXML
    private Button btnLtr;

    @FXML
    private Button btnRtl;

    @FXML
    private ListView<Integer> lvLeft;

    @FXML
    private ListView<Integer> lvRight;

    @FXML
    private RadioButton rbMultipleSelection;

    @FXML
    private RadioButton rbSingleSelection;

    @FXML
    void links(ActionEvent event) {
        try {
            if (rbSingleSelection.isSelected()) {
                int index = lvRight.getSelectionModel().getSelectedIndex();
                lvLeft.getItems().add(lvRight.getItems().get(index));
                lvRight.getItems().remove(index);
                Collections.sort(lvLeft.getItems());
            }
            if (rbMultipleSelection.isSelected()) {
                List<Integer> indexList = lvRight.getSelectionModel().getSelectedIndices();
                for (int i = 0; i < indexList.size(); i++) {
                    lvLeft.getItems().add(lvRight.getItems().get(indexList.get(i)));
                    lvRight.getItems().remove(i);
                    Collections.sort(lvLeft.getItems());
                }
            }
        }
        catch (IndexOutOfBoundsException ioobe) {
            System.out.println(ioobe);
        }
    }

    @FXML
    void rechts(ActionEvent event) {
        try {
        if (rbSingleSelection.isSelected()) {
            int index = lvLeft.getSelectionModel().getSelectedIndex();
            lvRight.getItems().add(lvLeft.getItems().get(index));
            lvLeft.getItems().remove(index);
            Collections.sort(lvRight.getItems());
        }
        if (rbMultipleSelection.isSelected()) {
            ObservableList<Integer> indexList = lvLeft.getSelectionModel().getSelectedIndices();
            for (int i = 0; i < indexList.size(); i++) {
                lvRight.getItems().add(lvLeft.getItems().get(indexList.get(i)));
                lvLeft.getItems().remove(i);
                Collections.sort(lvRight.getItems());
                }
            }
        }
        catch (IndexOutOfBoundsException ioobe) {
            System.out.println(ioobe);
        }
        }

    @FXML
    void auswaehlen(MouseEvent event) {
        if (rbMultipleSelection.isSelected()) {
            lvLeft.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
            lvRight.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        for (int i = 0; i < 101; i++) {
            lvLeft.getItems().add(i);
        }
    }
}
