
package com.mycompany.practicaarquitecturas.modelo;

public class Direccion extends Pais {
    private String calle;
    private String ciudad;
    private int codigoPostal;
    private Pais pais;

    public Direccion() {
    }

    public Direccion(String calle, String ciudad, int codigoPostal, Pais pais) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.pais = pais;
    }

    public String getCalle() {
        return calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getCodigoPostal() {
        return codigoPostal;
    }

    public Pais getPais() {
        return pais;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setCodigoPostal(int codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Direccion{");
        sb.append("calle=").append(calle);
        sb.append(", ciudad=").append(ciudad);
        sb.append(", codigoPostal=").append(codigoPostal);
        sb.append(", pais=").append(pais.getNombre());
        sb.append('}');
        return sb.toString();
    }

}