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
public class Paquete extends Envio implements Asegurable {
      double volumen;

    // Al constructor del paquete se le pasan los parámetros que necesita la clase padre
    // junto con el doble volumen que es propio de esta clase
    public Paquete(double volumen, String idSeguimiento, double peso, Direccion destino) {
        super(idSeguimiento, peso, destino);
        this.volumen = volumen;
    }

    /**
    * El método calcularPrecioFinal que implementa la clase paquete sigue 
    * su propia lógica partiendo de un precio base de 5.0 y aplicando 
    * modificaciones si el peso y el volumen superan un límite
    */
    @Override
    public double calcularPrecioFinal() {
        double precio = 5.0;
        if (this.peso > 5)  precio += (this.peso - 5) * 2.0; 
        if (this.volumen > 1.0) precio += 10.0;
        return precio;
    }

    // La clase consume la interfaz y por tanto implementa el método calcularSeguro
    @Override
    public double calcularSeguro(double valorMercancia) {
        return valorMercancia*0.3;
    }
}
