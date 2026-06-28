module ec.edu.espoch.calculadorainteerfazfxml {

    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.calculadorainteerfazfxml to javafx.fxml;
    exports ec.edu.espoch.calculadorainteerfazfxml;

    opens ec.edu.espoch.calculadorainteerfazfxml.controller.interfaces to javafx.fxml;
    exports ec.edu.espoch.calculadorainteerfazfxml.controller.interfaces;

}