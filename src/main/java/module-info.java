module com.example.autorennenfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.desktop;

    opens com.example.autorennenfx to javafx.fxml;
    exports com.example.autorennenfx;
}