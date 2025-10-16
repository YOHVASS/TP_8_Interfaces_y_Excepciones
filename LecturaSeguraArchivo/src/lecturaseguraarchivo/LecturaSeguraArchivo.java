/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lecturaseguraarchivo;

/**
 *
 * @author admin
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LecturaSeguraArchivo {
    public static void main(String[] args) {
        try (BufferedReader lector = new BufferedReader(new FileReader("C:\\Users\\admin\\Desktop\\Programacion II\\Java\\TP_8_Interfaces y Excepciones\\datos.txt"))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}