package org.example.sbopgave4kliktaeller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label lblCounter;

    private int counter = 0;

    @FXML
    private void onClick() {
        counter++;
        lblCounter.setText("Antal klik: " + counter);

        if (counter >= 20) {
            lblCounter.setText("du er OP nu! (" + counter + " klik)");
            lblCounter.setStyle("-fx-text-fill: gold; -fx-font-weight: bold;");
        } else if (counter >= 10) {
            lblCounter.setStyle("-fx-text-fill: red;");
        }
    }
}