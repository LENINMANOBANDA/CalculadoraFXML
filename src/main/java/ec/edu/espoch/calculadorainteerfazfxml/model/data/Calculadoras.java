/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.calculadorainteerfazfxml.model.data;

import ec.edu.espoch.calculadorainteerfazfxml.model.access.Intercalculadora;
import ec.edu.espoch.calculadorainteerfazfxml.model.objecto.Calculadora;

/**
 *
 * @author USUARIO
 */
public class Calculadoras implements Intercalculadora {
     public double sumar(Calculadora calculadora) {

        return calculadora.getN1() + calculadora.getN2();
    }
    
}
