module com.mycompany.colacircularfx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.colacircularfx.controller to javafx.fxml;
    exports com.mycompany.colacircularfx;
    exports com.mycompany.colacircularfx.controller;
    exports com.mycompany.colacircularfx.model;
    exports com.mycompany.colacircularfx.view;
}
