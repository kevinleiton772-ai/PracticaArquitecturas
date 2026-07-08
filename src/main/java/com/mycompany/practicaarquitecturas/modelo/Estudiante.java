
package com.mycompany.practicaarquitecturas.modelo;

public class Estudiante extends Persona{
    private int idEstudiante;

    public Estudiante() {
    }

    public Estudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public Estudiante(int idEstudiante, String nombre, String apellidos, int cedula, Direccion direccion) {
        super(nombre, apellidos, cedula, direccion);
        this.idEstudiante = idEstudiante;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    @Override
    public String toString() {
    return "===== ESTUDIANTE =====\n"
            + "Nombres: " + getNombre() + "\n"
            + "Apellidos: " + getApellidos() + "\n"
            + "Cédula: " + getCedula() + "\n"
            + "Dirección:\n" + getDireccion();
}

    @Override
    public void identificacion() {
        System.out.println("Clase Estudiante");
    }

    
    
    
}