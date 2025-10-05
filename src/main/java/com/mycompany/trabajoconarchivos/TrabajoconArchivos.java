package com.mycompany.trabajoconarchivos;
import java.io.*;
public class TrabajoconArchivos {

    public static void main(String[] args) {
        // Nombre del archivo
        String nombreArchivo = "my_notes.txt";

        // Escritura de Archivo de Texto
        try {
            // FileWriter permite escribir texto en un archivo
            FileWriter escritor = new FileWriter(nombreArchivo);
            escritor.write("Primera nota: Hola mi nombre es Joel.\n");
            escritor.write("Segunda nota: Naci el 04 de Mayo del 2007.\n");
            escritor.write("Tercera nota: Estudio en la Universidad Estatal Amazonica.\n");
            escritor.close(); // Cerramos el archivo después de escribir
            System.out.println("Archivo creado y escrito correctamente.\n");

        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir el archivo: " + e.getMessage());
        }

        // Lectura de Archivo de Texto
        try {
            // FileReader y BufferedReader permiten leer el archivo línea por línea
            FileReader lector = new FileReader(nombreArchivo);
            BufferedReader buffer = new BufferedReader(lector);

            System.out.println("Contenido del archivo línea por línea:\n");
            String linea;
            while ((linea = buffer.readLine()) != null) {
                System.out.println(linea);
            }

            buffer.close(); // Cerramos el lector
            lector.close(); // Cerramos el archivo
            System.out.println("\nEl archivo '" + nombreArchivo + "' ha sido cerrado correctamente.");

        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo: " + e.getMessage());
        }
    }
}
