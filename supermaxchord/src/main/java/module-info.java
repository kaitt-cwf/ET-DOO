module com.reyes.supermaxchord {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.araya.reyes.supermaxchord to javafx.fxml;
    opens com.araya.reyes.supermaxchord.controller to javafx.fxml;
    opens com.araya.reyes.supermaxchord.model to javafx.base;
    exports com.araya.reyes.supermaxchord;
}