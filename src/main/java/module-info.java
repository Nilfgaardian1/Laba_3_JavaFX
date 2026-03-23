module com.example.laba_3_javafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.laba_3_javafx to javafx.fxml;
    exports com.example.laba_3_javafx;
}