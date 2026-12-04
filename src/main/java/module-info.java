module org.example.testtwo {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.testtwo to javafx.fxml;
    exports org.example.testtwo;
}