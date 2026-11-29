module com.db440 {
    requires transitive javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires transitive java.sql;
    exports com.db440;
    opens com.db440 to javafx.fxml;
}
