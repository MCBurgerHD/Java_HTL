package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.text.ParseException;
import java.util.ResourceBundle;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;


public class AppController implements Initializable {


    @FXML
    private Button berechne;

    @FXML
    private Button loesche;

    @FXML
    private TextArea texArea;

    @FXML
    private TextField zahl1;

    @FXML
    private TextField zahl2;

    @FXML
    void loeschen(ActionEvent event) {
        texArea.clear();
        zahl1.clear();
        zahl2.clear();
    }

    @FXML
    void rechne(ActionEvent event) {
        if (zahl2.getText().isEmpty() || zahl1.getText().isEmpty()) {
            texArea.appendText("Eines der Felder ist LEER!\n");
        }
        try {
            Integer.parseInt(zahl1.getText());
            Integer.parseInt(zahl2.getText());
        } catch (NumberFormatException nfe) {
            texArea.appendText("Keine Gültige Zahl!\n");
        }
        double zahl1Zahl = Double.parseDouble(zahl1.getText());
        double zahl2Zahl = Double.parseDouble(zahl2.getText());
        double ergebnisPlus = zahl1Zahl + zahl2Zahl;
        texArea.appendText(zahl1Zahl + " + " + zahl2Zahl + " = " + ergebnisPlus + "\n");
        double ergebnisMinus = zahl1Zahl - zahl2Zahl;
        texArea.appendText(zahl1Zahl + " - " + zahl2Zahl + " = " + ergebnisMinus + "\n");
        double ergebnisMal = zahl1Zahl * zahl2Zahl;
        texArea.appendText(zahl1Zahl + " * " + zahl2Zahl + " = " + ergebnisMal + "\n");
        if (zahl2Zahl == 0) {
            texArea.appendText("Division durch 0 nicht möglich!\n");
        }
        else {
            double ergebnisDurch = zahl1Zahl / zahl2Zahl;
            texArea.appendText(zahl1Zahl + " / " + zahl2Zahl + " = " + ergebnisDurch + "\n");
        }
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
