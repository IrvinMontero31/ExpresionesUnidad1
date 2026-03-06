/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.RegexValidator;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class RegexController {

    RegexValidator validator = new RegexValidator();

    private void mostrarResultado(boolean resultado, JTextField campo) {

        if (resultado) {
            JOptionPane.showMessageDialog(null, "VALIDADO");
        } else {
            JOptionPane.showMessageDialog(null, "NO VALIDADO");
        }

        campo.setText("");
    }
    // FECHA

    public void evaluarFecha(JTextField campo) {

        boolean r = validator.validarFecha(campo.getText());
        mostrarResultado(r, campo);

    }

    // CURP
    public void evaluarCURP(JTextField campo) {

        boolean r = validator.validarCURP(campo.getText());
        mostrarResultado(r, campo);

    }

    // RFC
    public void evaluarRFC(JTextField campo) {

        boolean r = validator.validarRFC(campo.getText());
        mostrarResultado(r, campo);

    }

    // PLACAS
    public void evaluarPlacas(JTextField campo) {

        boolean r = validator.validarPlacas(campo.getText());
        mostrarResultado(r, campo);

    }

    // CODIGO DE BARRAS
    public void evaluarCodigoBarras(JTextField campo) {

        boolean r = validator.validarCodigoBarras(campo.getText());
        mostrarResultado(r, campo);

    }

    // CLAVE EGRESADO
    public void evaluarClaveEgresado(JTextField campo) {

        boolean r = validator.validarClaveEgresado(campo.getText());
        mostrarResultado(r, campo);

    }

    // CLAVE LECTOR
    public void evaluarClaveLector(JTextField campo) {

        boolean r = validator.validarClaveLector(campo.getText());
        mostrarResultado(r, campo);

    }

    // CODIGO POSTAL
    public void evaluarCodigoPostal(JTextField campo) {

        boolean r = validator.validarCodigoPostal(campo.getText());
        mostrarResultado(r, campo);

    }

    // CONTRASEÑA
    public void evaluarPassword(JTextField campo) {

        boolean r = validator.validarPassword(campo.getText());
        mostrarResultado(r, campo);

    }

    // NUMERO DE CONTROL
    public void evaluarNumeroControl(JTextField campo) {

        boolean r = validator.validarNumeroControl(campo.getText());
        mostrarResultado(r, campo);

    }

    // VIN
    public void evaluarVIN(JTextField campo) {

        boolean r = validator.validarVIN(campo.getText());
        mostrarResultado(r, campo);

    }

    // TARJETA BANCARIA
    public void evaluarTarjeta(JTextField campo) {

        boolean r = validator.validarTarjeta(campo.getText());
        mostrarResultado(r, campo);

    }

    // TARJETA ELECTORAL
    public void evaluarINE(JTextField campo) {

        boolean r = validator.validarINE(campo.getText());
        mostrarResultado(r, campo);

    }

    // TAMAÑO ARCHIVO
    public void evaluarTamArchivo(JTextField campo) {

        boolean r = validator.validarTamArchivo(campo.getText());
        mostrarResultado(r, campo);

    }

}
