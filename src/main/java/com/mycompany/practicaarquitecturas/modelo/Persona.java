
package com.mycompany.practicaarquitecturas.modelo;

public class Persona implements Humano {

    private String nombre;
    private String apellidos;
    private int cedula;
    private Direccion direccion;

    public Persona() {
    }

    public Persona(String nombre, String apellidos, int cedula, Direccion direccion) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + ", apellidos=" + apellidos + ", cedula=" + cedula + ", direccion=" + direccion + '}';
    }

    @Override
    public void identificacion() {
        System.out.println("Clase Persona");
    }
    
    public boolean validarCedulaEcuatoriana() {

    String cedulaTexto = String.valueOf(cedula);

    if (!cedulaTexto.matches("\\d+")) {
        throw new NumberFormatException("Solo se permiten números.");
    }

    if (cedulaTexto.length() != 10) {
        return false;
    }

    int provincia = Integer.parseInt(cedulaTexto.substring(0, 2));

    if (provincia < 1 || provincia > 24) {
        return false;
    }

    int tercerDigito = Integer.parseInt(cedulaTexto.substring(2, 3));

    if (tercerDigito >= 6) {
        return false;
    }

    int suma = 0;

    for (int i = 0; i < 9; i++) {

        int numero = Integer.parseInt(cedulaTexto.substring(i, i + 1));

        if (i % 2 == 0) {
            numero *= 2;

            if (numero > 9) {
                numero -= 9;
            }
        }

        suma += numero;
    }

    int verificador = (10 - (suma % 10)) % 10;

    return verificador == Integer.parseInt(cedulaTexto.substring(9));
}
    
}