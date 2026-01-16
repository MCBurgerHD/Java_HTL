package controller;

import javafx.animation.RotateTransition;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;


public class AppController implements Initializable {


    @FXML
    private StackPane pane;

    @FXML
    void rotate(MouseEvent event) {
        RotateTransition rt = new RotateTransition(Duration.millis(3000), pane);
        rt.setByAngle(180);
        rt.setAutoReverse(true);
        rt.setCycleCount(2);
        rt.play();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
