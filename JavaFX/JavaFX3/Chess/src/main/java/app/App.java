package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;



public class App extends Application {


    @Override
    public void start(Stage stage) {
        GridPane root = new GridPane();
        stage.setScene(new Scene(root));
        Rectangle rectangle;


        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                rectangle = new Rectangle(80, 80);
                if ((i + j) % 2 == 0) {
                    rectangle.setFill(Color.WHITE);
                    root.add(rectangle, i, j);
                    Rectangle tempRectangle = rectangle;
                    rectangle.setOnMouseClicked(event -> {
                        if (tempRectangle.getFill() == Color.WHITE) {
                            tempRectangle.setFill(Color.RED);
                        } else {
                            tempRectangle.setFill(Color.WHITE);
                        }
                    });

                } else {
                    Rectangle rectBlack = new Rectangle(80, 80);
                    rectBlack.setFill(Color.BLACK);
                    root.add(rectangle, i, j);
                    Rectangle tempRectangle = rectangle;
                    rectangle.setOnMouseClicked(event -> {
                        if (tempRectangle.getFill() == Color.BLACK) {
                            tempRectangle.setFill(Color.RED);
                        } else {
                            tempRectangle.setFill(Color.BLACK);
                        }
                    });
                }
            }
        }

        stage.setTitle("Chess");
        stage.show();
    }
}

