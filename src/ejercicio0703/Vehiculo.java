/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio0703;

import java.math.BigDecimal;

/**
 *
 * @author maceh
 */
abstract class Vehiculo {
    private String placa;
    private String marca;
    private BigDecimal precioAlquilerBase;

    public Vehiculo(String placa, String marca, BigDecimal precioAlquilerBase) {
        this.placa = placa;
        this.marca = marca;
        this.precioAlquilerBase = precioAlquilerBase;
    }

    /**
     * @return the placa
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * @param placa the placa to set
     */
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    /**
     * @return the marca
     */
    public String getMarca() {
        return marca;
    }

    /**
     * @param marca the marca to set
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * @return the precioAlquilerBase
     */
    public BigDecimal getPrecioAlquilerBase() {
        return precioAlquilerBase;
    }

    /**
     * @param precioAlquilerBase the precioAlquilerBase to set
     */
    public void setPrecioAlquilerBase(BigDecimal precioAlquilerBase) {
        if(precioAlquilerBase.compareTo(new BigDecimal(100))==-1){
            System.out.println("El valor no es aceptado"); 
        }else{
        this.precioAlquilerBase = precioAlquilerBase;
    }
    
}
 public abstract BigDecimal calcularCostoTotal();
 
}  
