package controller;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;


import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;


public class AppController implements Initializable {

    @FXML
    private Slider breite;

    @FXML
    private ChoiceBox<Paint> choiceBox;

    @FXML
    private Label flaeche;

    @FXML
    private Slider hoehe;

    @FXML
    private Rectangle rechteck;


    @FXML
    void breiteHoch(MouseEvent event) {
        flaeche.setText(String.valueOf(breite.getValue() * hoehe.getValue()));
    }

    @FXML
    void hoeheRunter(MouseEvent event) {
        flaeche.setText(String.valueOf(breite.getValue() * hoehe.getValue()));
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        breite.setMax(400);
        hoehe.setMax(400);
        breite.setMin(0);
        hoehe.setMin(0);
        breite.valueProperty().bindBidirectional(rechteck.widthProperty());
        hoehe.valueProperty().bindBidirectional(rechteck.heightProperty());

        choiceBox.getItems().addAll(Color.RED, Color.BEIGE, Color.BLUE, Color.GREEN, Color.ALICEBLUE, Color.AZURE, Color.FIREBRICK);

        rechteck.fillProperty().bindBidirectional(choiceBox.valueProperty());

    }

}
