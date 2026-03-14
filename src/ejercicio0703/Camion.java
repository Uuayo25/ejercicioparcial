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
public class Camion extends Vehiculo{
    private BigDecimal capacidadToneladas;

    public Camion(BigDecimal capacidadToneladas, String placa, String marca, BigDecimal precioAlquilerBase) {
        super(placa, marca, precioAlquilerBase);
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public BigDecimal calcularCostoTotal() {
        BigDecimal costo=BigDecimal.ZERO;
        costo=getPrecioAlquilerBase().add(new BigDecimal(300));
        return costo;
        
    }

    /**
     * @return the capacidadToneladas
     */
    public BigDecimal getCapacidadToneladas() {
        return capacidadToneladas;
    }

    /**
     * @param capacidadToneladas the capacidadToneladas to set
     */
    public void setCapacidadToneladas(BigDecimal capacidadToneladas) {
        this.capacidadToneladas = capacidadToneladas;
    }
    
    
}
