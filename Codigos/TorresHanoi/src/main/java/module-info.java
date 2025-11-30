module com.briansystems.torreshanoi {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.briansystems.torreshanoi to javafx.fxml;
    exports com.briansystems.torreshanoi;
    exports com.briansystems.torreshanoi.controller;
    opens com.briansystems.torreshanoi.controller to javafx.fxml;
}