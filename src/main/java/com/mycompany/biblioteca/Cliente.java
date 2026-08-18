package com.mycompany.biblioteca;

/**
 *
 * @author ESTUDIANTES
 */

public class Cliente extends Persona {

    private int codigoCliente;

    public Cliente() {
    }

    public Cliente(String nombre, String apellido, String documento, int edad, int codigoCliente) {
        super(nombre, apellido, documento, edad);
        this.codigoCliente = codigoCliente;
    }

    public int getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(int codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "codigoCliente=" + codigoCliente +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", documento='" + getDocumento() + '\'' +
                ", edad=" + getEdad() +
                '}';
    }
}
