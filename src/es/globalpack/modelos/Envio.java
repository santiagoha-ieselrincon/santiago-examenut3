/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.globalpack.modelos;

import es.globalpack.modelos.detalles.Direccion;
import java.util.Objects;

/**
 *
 * @author Alumno
 */
public abstract class Envio {
    /**
     * La clase padre Envio contiene los parámetros comunes a los envíos
     */
    protected String idSeguimiento;
    protected double peso;
    protected Direccion destino;
    String[] historialParadas = new String[3];

    /**
     * EL constructor inicializa el objeto con los datos que se le suministran
     * y empieza con el historial sin registros
     * @param idSeguimiento
     * @param peso
     * @param destino 
     */
    public Envio(String idSeguimiento, double peso, Direccion destino) {
        this.idSeguimiento = idSeguimiento;
        this.peso = peso;
        this.destino = destino;
        
        for (int i = 0; i < historialParadas.length; i++) {
            historialParadas[i] = "Sin registro";
        }
    }

    // método abstracto que deben sobreescribir las clases que hereden
    public abstract double calcularPrecioFinal();

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 73 * hash + Objects.hashCode(this.idSeguimiento);
        return hash;
    }

    // Se sobreescribe el metodo equals para que compare el idSeguimiento
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Envio other = (Envio) obj;
        return Objects.equals(this.idSeguimiento, other.idSeguimiento);
    }

    // Método auxiliar para modificar el historial de paradas
    public void setHistorialParadas(String[] paradas) {
        for (int i = 0; i < paradas.length; i++) {
            this.historialParadas[i] = paradas[i];
            
        }
    }

    // método auxiliar para mostrar el historial de paradas
    public void mostrarHistorial() {
        for (int i = 0; i < historialParadas.length; i++) {
            System.out.println(historialParadas[i]);
        }
    }
}
