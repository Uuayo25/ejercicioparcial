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
public class Motocicleta extends Vehiculo{
    private Integer cilindrada;

    public Motocicleta(Integer cilindrada, String placa, String marca, BigDecimal precioAlquilerBase) {
        super(placa, marca, precioAlquilerBase);
        this.cilindrada = cilindrada;
    }

        
    /**
     * @return the cilindrada
     */
    public Integer getCilindrada() {
        return cilindrada;
    }

    /**
     * @param cilindrada the cilindrada to set
     */
    public void setCilindrada(Integer cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public BigDecimal calcularCostoTotal() {
        BigDecimal costo=BigDecimal.ZERO;
        costo=getPrecioAlquilerBase().subtract(new BigDecimal (50));
        return costo;
    }
    
}
