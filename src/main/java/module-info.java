module dk.shiftmanager {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    exports dk.shiftmanager;
    opens dk.shiftmanager to javafx.fxml;

}