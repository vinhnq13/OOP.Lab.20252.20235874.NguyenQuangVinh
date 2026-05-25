package hust.soict.hedspi.javafx;

import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {
    @FXML
    private Pane drawingArea;

    private boolean eraserMode = false;

    @FXML
    private void initialize() {
        drawingArea.addEventHandler(MouseEvent.MOUSE_DRAGGED, event -> {
            Circle point = new Circle(event.getX(), event.getY(), eraserMode ? 12 : 4);
            point.setFill(eraserMode ? Color.WHITE : Color.BLACK);
            drawingArea.getChildren().add(point);
        });
    }

    @FXML
    private void activatePen() {
        eraserMode = false;
    }

    @FXML
    private void activateEraser() {
        eraserMode = true;
    }

    @FXML
    private void clear() {
        drawingArea.getChildren().clear();
    }
}
