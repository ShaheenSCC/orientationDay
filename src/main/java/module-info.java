module org.example.orientationday {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires jdk.incubator.vector;


    opens org.example.orientationday to javafx.fxml;
    exports org.example.orientationday;
}