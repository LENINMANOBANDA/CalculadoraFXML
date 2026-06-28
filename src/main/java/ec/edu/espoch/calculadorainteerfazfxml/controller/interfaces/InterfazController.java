package ec.edu.espoch.calculadorainteerfazfxml.controller.interfaces;

import ec.edu.espoch.calculadorainteerfazfxml.controller.model.ControllerCalculadora;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class InterfazController implements Initializable {

    @FXML
    private TextField txtNumero1;

    @FXML
    private TextField txtNumero2;

    @FXML
    private Label lblResultado;

    private ControllerCalculadora controller;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        controller = new ControllerCalculadora(this);
    }

    @FXML
    private void sumar() {
        controller.controller();
    }

    public String getN1() {
        return txtNumero1.getText();
    }

    public String getN2() {
        return txtNumero2.getText();
    }

    public void mostar(double resultado) {
        lblResultado.setText("Resultado : " + resultado);
    }

    public void mostraerror() {
        lblResultado.setText("Error datos incorrectos");
    }
}
