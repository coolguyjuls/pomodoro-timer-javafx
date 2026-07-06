module com.webapptest.pomodorotimerjavafx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.desktop;

    opens com.webapptest.pomodorotimerjavafx to javafx.fxml;
    exports com.webapptest.pomodorotimerjavafx;
}