/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package e.commerce_tp8;

/**
 *
 * @author admin
 */
public class EcommerceMain {
    public static void main(String[] args) {
        
        Cliente cliente = new Cliente("Sofia Lopez", "sofia.lopez@email.com");
        Pedido pedido = new Pedido(cliente);
        
        pedido.agregarProducto(new Producto("Laptop Gamer", 1500.00));
        pedido.agregarProducto(new Producto("Mouse Inalambrico", 50.00));
        
        double subTotal = pedido.calcularTotal();
        System.out.printf("--- Calculo Inicial ---\nSubtotal del Pedido: $%.2f\n\n", subTotal); 
        
        // Pago con Descuento (TarjetaCredito)
        TarjetaCredito pagoTC = new TarjetaCredito();
        System.out.println("--- Procesando con Tarjeta de Credito (con Descuento) ---");
        double totalConDescuento = pagoTC.aplicarDescuento(subTotal, 5.0); // 5% de descuento
        if (pagoTC.procesarPago(totalConDescuento)) {
            System.out.println("Pago con TC exitoso.");
        }
        
        System.out.println("\n--- Procesando con PayPal (sin Descuento) ---");
        
        // Otra forma de Pago (PayPal)
        PayPal pagoPP = new PayPal();
        if (pagoPP.procesarPago(subTotal)) {
            System.out.println("Pago con PayPal exitoso.");
        }
        
        System.out.println("\n--- Notificacion de Cambio de Estado ---");
        
        // Notificacion al Cliente
        pedido.cambiarEstado("ENVIADO");
        pedido.cambiarEstado("ENTREGADO");
    }
}
