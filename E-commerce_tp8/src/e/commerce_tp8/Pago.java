/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package e.commerce_tp8;

/**
 *
 * @author admin
 */
// Interfaz para el procesamiento base de transacciones.
public interface Pago {
    /** Proesa el monto de pago de una transaccion.
     * La cantidad a pagar.
     * return true si el pago fue exitoso, false en caso contrario.
     */
    boolean procesarPago(double monto);
}
