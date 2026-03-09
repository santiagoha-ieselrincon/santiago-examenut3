/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.globalpack.modelos.detalles;

/**
 *
 * @author Alumno
 */
public class Direccion {
    /**
     * La clase dirección tiene 3 parámetros de tipo string
     * la calle, el codigo postal y la ciduad
     */
    private String calle;
    private String codigoPostal;
    private String ciudad;

    public Direccion(String calle, String codigoPostal, String ciudad) {
        this.calle = calle;
        this.codigoPostal = codigoPostal;
        this.ciudad = ciudad;
    }

    // Se sobrescribe el metodo toString para que muestra todos los campos
    @Override
    public String toString() {
        return "Direccion{" + "calle=" + calle + ", codigoPostal=" + codigoPostal + ", ciudad=" + ciudad + '}';
    }

    // Se usa este método auxiliar para conseguir la ciduad específicamente
    public String getCiudad() {
        return ciudad;
    }
    
}
