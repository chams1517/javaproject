module com.example.cinema_sys {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.desktop;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.google.gson;
    requires java.net.http;
    opens model to com.google.gson;
    opens controller to javafx.fxml;

    opens app to javafx.graphics;
    exports app;

    opens com.example.cinema_sys to javafx.fxml;
    exports com.example.cinema_sys;
}