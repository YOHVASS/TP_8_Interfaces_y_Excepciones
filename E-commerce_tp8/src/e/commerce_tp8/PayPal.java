/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce_tp8;

/**
 *
 * @author admin
 */

public class PayPal implements Pago {
    
    // Implementacion de Pago
    @Override
    public boolean procesarPago(double monto) {
        System.out.printf("Procesando pago con PayPal por $%.2f...\n", monto);
        return true; 
    }
}