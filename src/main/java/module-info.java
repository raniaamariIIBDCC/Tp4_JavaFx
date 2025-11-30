module ma.enset.tp4_javafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens ma.enset.tp4_javafx to javafx.fxml;
    exports ma.enset.tp4_javafx;
}