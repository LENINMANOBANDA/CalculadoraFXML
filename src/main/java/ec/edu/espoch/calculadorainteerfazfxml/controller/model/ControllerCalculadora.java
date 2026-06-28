/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadorainteerfazfxml.controller.model;

import ec.edu.espoch.calculadorainteerfazfxml.controller.interfaces.InterfazController;
import ec.edu.espoch.calculadorainteerfazfxml.model.access.Intercalculadora;
import ec.edu.espoch.calculadorainteerfazfxml.model.data.Calculadoras;
import ec.edu.espoch.calculadorainteerfazfxml.model.objecto.Calculadora;

/**
 *
 * @author USUARIO
 */
public class ControllerCalculadora {

    private Calculadora calculadora;
    
    private InterfazController interfazController;
    private Intercalculadora intercalculadora = new Calculadoras();

    public ControllerCalculadora(InterfazController interfazController) {
        calculadora = new Calculadora();
        this.interfazController = interfazController;
    }

    public void controller() {

        try {

            double n1 = Double.parseDouble(interfazController.getN1());
            double n2 = Double.parseDouble(interfazController.getN2());

            calculadora.setN1(n1);
            calculadora.setN2(n2);

            double resultado = intercalculadora.sumar(calculadora);

            interfazController.mostar(resultado);

        } catch (Exception e) {

            interfazController.mostraerror();

        }

    }

}
