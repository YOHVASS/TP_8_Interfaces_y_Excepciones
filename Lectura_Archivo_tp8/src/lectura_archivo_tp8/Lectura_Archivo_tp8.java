/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lectura_archivo_tp8;

/**
 *
 * @author admin
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Lectura_Archivo_tp8 {
    
    
    public static void main(String[] args) {
        
       
        try {
            File archivo = new File("C:\\Users\\admin\\Desktop\\Programacion II\\Java\\TP_8_Interfaces y Excepciones\\datos.txt");
            Scanner lector = new Scanner(archivo);
            while (lector.hasNextLine()) {
                System.out.println(lector.nextLine());
            }
            lector.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: Archivo no encontrado.");
        }
    }
}