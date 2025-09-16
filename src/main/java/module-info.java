module edu.banki.eventdemo2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.banki.eventdemo2 to javafx.fxml;
    exports edu.banki.eventdemo2;
}