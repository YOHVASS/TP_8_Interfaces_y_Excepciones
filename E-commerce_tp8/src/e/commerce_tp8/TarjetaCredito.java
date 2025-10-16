/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce_tp8;

/**
 *
 * @author admin
 */
public class TarjetaCredito implements PagoConDescuento {
    
    @Override
    public double aplicarDescuento(double monto, double porcentaje) {
        double descuento = monto * (porcentaje / 100.0);
        System.out.printf("  -> Descuento de %.2f%% aplicado: -%.2f\n", porcentaje, descuento);
        return monto - descuento;
    }

    // Implementacion de Pago (heredado a traves de PagoConDescuento)
    @Override
    public boolean procesarPago(double monto) {
        System.out.printf("Procesando pago con Tarjeta de Credito por $%.2f...\n", monto);
        return true; 
    }
}