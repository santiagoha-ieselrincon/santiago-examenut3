/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.globalpack.modelos;

import es.globalpack.modelos.detalles.Direccion;

/**
 *
 * @author Alumno
 */
public class Sobre extends Envio {
    boolean esAcolchado;

    // Al constructor del sobre se le pasan los parámetros que necesita la clase padre
    // junto con el boolean esAcolchado que es propio de esta clase
    public Sobre(boolean esAcolchado, String idSeguimiento, double peso, Direccion destino) {
        super(idSeguimiento, peso, destino);
        this.esAcolchado = esAcolchado;
    }

    /**
    * El método calcularPrecioFinal que implementa la clase sobre sigue su
    * propia lógica partiendo de un precio base de 2.0 y aplicando modificaciones
    * si el sobre es acolchado y si la ciudad de destino es Las Palmas
    */
    @Override
    public double calcularPrecioFinal() {
        double precio = 2.0;
        if (this.esAcolchado) precio += 1.5; 
        if ("Las Palmas".equals(this.destino.getCiudad())) precio -= 0.5;
        return precio;
    }
}
