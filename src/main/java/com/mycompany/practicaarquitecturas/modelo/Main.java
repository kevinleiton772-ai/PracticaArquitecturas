
package com.mycompany.practicaarquitecturas.modelo;


public class Main {
    
    public static void main(String[] args) {
        Pais p = new Pais();
        p.setNombre("Ecuador");
        p.setCapital("Quito");
        
        // objeto o instancia de Direccion 
        
        Direccion d = new Direccion ();
        d.setCalle("Bolivar");
        d.setCiudad("Ibarra");
        d.setCodigoPostal(100100);
        d.setPais(p);
        System.out.println(d.toString());

        
    }
    
}
