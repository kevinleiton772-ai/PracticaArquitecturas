package com.mycompany.practicaarquitecturas.modelo;

import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        // OBJETO PAIS
        Pais p = new Pais();
        p.setNombre("Ecuador");
        p.setCapital("Quito");

        // OBJETO DIRECCION
        Direccion d = new Direccion();
        d.setCalle("Bolívar");
        d.setCiudad("Ibarra");
        d.setCodigoPostal(100100);
        d.setPais(p);

        System.out.println(d.toString());

        // objeto estudiante 
        Estudiante e = new Estudiante();

        e.setNombre(JOptionPane.showInputDialog("Ingrese sus nombre"));
        e.setApellidos(JOptionPane.showInputDialog("Ingrese sus apellido"));

        // validad cedula 
        
        while (true) {
        try {
        int cedula = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese su cédula"));

        e.setCedula(cedula);

        if (e.validarCedulaEcuatoriana()) {
            break; 
        }

        JOptionPane.showMessageDialog(null,
                "La cédula ecuatoriana no es válida.");
k
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null,
                "Solo se permiten números.");
        }
    }

        // DIRECCIÓN
        Direccion dir = new Direccion();

        dir.setCalle(JOptionPane.showInputDialog("Ingrese su dirección"));
        dir.setCiudad(JOptionPane.showInputDialog("Ingrese la ciudad donde reside"));
        dir.setCodigoPostal(Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese el código postal")));
        dir.setPais(p);

        e.setDireccion(dir);

        JOptionPane.showMessageDialog(null, e.toString());

        System.out.println(e.toString());
    }

}