module cl.duoc.thelegendofdiscounts {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports cl.duoc.thelegendofdiscounts;
    opens cl.duoc.thelegendofdiscounts to javafx.fxml;
    exports cl.duoc.thelegendofdiscounts.controller;
    opens cl.duoc.thelegendofdiscounts.controller to javafx.fxml;
}