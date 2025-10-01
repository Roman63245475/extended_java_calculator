module roman.extended_simple_calculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens roman.extended_simple_calculator to javafx.fxml;
    exports roman.extended_simple_calculator;
}