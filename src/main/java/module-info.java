module com.zbi.stacktrace {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.zbi.stacktrace to javafx.fxml;
    exports com.zbi.stacktrace;
}