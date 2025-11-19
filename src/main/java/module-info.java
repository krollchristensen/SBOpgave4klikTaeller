module org.example.sbopgave4kliktaeller {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.sbopgave4kliktaeller to javafx.fxml;
    exports org.example.sbopgave4kliktaeller;
}