/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class RegexValidator {

    public boolean validarFecha(String texto) {
        return Pattern.matches("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/[0-9]{4}$", texto);
    }

    public boolean validarCURP(String texto) {
        return Pattern.matches("^[A-Z]{4}[0-9]{6}[HM][A-Z]{5}[0-9]{2}$", texto);
    }

    public boolean validarRFC(String texto) {
        return Pattern.matches("^[A-ZÑ&]{3,4}[0-9]{6}[A-Z0-9]{3}$", texto);
    }

    public boolean validarPlacas(String texto) {
        return Pattern.matches("^[A-Z]{3}[0-9]{3,4}$", texto);
    }

    public boolean validarCodigoBarras(String texto) {
        return Pattern.matches("^[0-9]{13}$", texto);
    }

    public boolean validarClaveEgresado(String texto) {
        return Pattern.matches("^[A-Z][0-9]{6}$", texto);
    }

    public boolean validarClaveLector(String texto) {
        return Pattern.matches("^[A-Z]{3}[0-9]{6}$", texto);
    }

    public boolean validarCodigoPostal(String texto) {
        return Pattern.matches("^[0-9]{5}$", texto);
    }

    public boolean validarPassword(String texto) {
        return Pattern.matches("^(?=.*[A-Za-z])(?=.*[0-9])[A-Za-z0-9]{8,}$", texto);
    }

    public boolean validarNumeroControl(String texto) {
        return Pattern.matches("^C?[0-9]{8}$", texto);
    }

    public boolean validarVIN(String texto) {
        return Pattern.matches("^[A-HJ-NPR-Z0-9]{17}$", texto);
    }

    public boolean validarTarjeta(String texto) {
        return Pattern.matches("^[0-9]{16}$", texto);
    }

    public boolean validarINE(String texto) {
        return Pattern.matches("^[0-9]{13}$", texto);
    }

    public boolean validarTamArchivo(String texto) {
        return Pattern.matches("^[0-9]+(KB|MB|GB)$", texto);
    }

}
