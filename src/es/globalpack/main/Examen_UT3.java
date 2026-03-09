/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package es.globalpack.main;

import es.globalpack.modelos.Paquete;
import es.globalpack.modelos.detalles.Direccion;

/**
 *
 * @author Alumno
 */
public class Examen_UT3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Se crean los datos que se piden (una dirección y un paquete)
        Direccion dir1 = new Direccion("Falsa 1", "00999", "Altocielo");
        Paquete pak1 = new Paquete(0.85, "x98df-4", 6.0, dir1);
        
        /**
         * Se accede al array del historial de paradas mediante
         * un método auxiliar dado que el parámetro no es público
         * y se insertan los datos que se indican en el enunciado
         */  
        String[] datos = new String[2];
        datos[0] = "Madrid";
        datos[1] = "Sevilla";
        pak1.setHistorialParadas(datos);
        pak1.mostrarHistorial();
        
        // Se calcula el precio final del paquete y se muestra
        // junto con el seguro que le corresponde
        double pf = pak1.calcularPrecioFinal();
        System.out.println("Precio Final: (" + pf + ")");
        System.out.println("Valor del seguro: (" + pak1.calcularSeguro(pf) + ")");
    }
    
}
