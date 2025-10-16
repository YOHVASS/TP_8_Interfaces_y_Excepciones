/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package e.commerce_tp8;

/**
 *
 * @author admin
 */

public interface PagoConDescuento extends Pago {
    // Aplica un porcentaje de descuento al monto. 
     
    double aplicarDescuento(double monto, double porcentaje);
}
