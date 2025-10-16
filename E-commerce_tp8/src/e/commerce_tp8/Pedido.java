/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce_tp8;

/**
 *
 * @author admin
 */
import java.util.ArrayList;
import java.util.List;


public class Pedido implements Pagable {
    private Cliente cliente;
    private List<Producto> productos;
    private String estado;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = "PENDIENTE";
    }

    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }

    // Metodo que notifica al cliente al cambiar el estado
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        String mensaje = "Su pedido de " + cliente.getNombre() + " ha cambiado de estado a: " + nuevoEstado;
        // Uso de la interfaz Notificable
        cliente.notificar(mensaje); 
    }

    // Implementacion de Pagable
    @Override
    public double calcularTotal() {
        double total = 0;
        for (Pagable p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }
}
