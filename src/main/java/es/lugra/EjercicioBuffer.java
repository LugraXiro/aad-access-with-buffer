package es.lugra;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class EjercicioBuffer {
    
    /**
     * Escribe texto en un fichero sin usar buffer.
     *
     * @param ruta  Ruta del fichero
     * @param texto Texto a escribir
     */
    public static void escribirSinBuffer(String ruta, String texto) {
        try (FileWriter fw = new FileWriter(ruta)) {
            fw.write(texto);
            System.out.println("Escritura sin buffer completada.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Escribe texto en un fichero usando un flujo con buffer.
     *
     * @param ruta  Ruta del fichero
     * @param texto Texto a escribir
     */
    public static void escribirConBuffer(String ruta, String texto) {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(ruta), "UTF-8"))) {
            bw.write(texto);
            System.out.println("Escritura con buffer completada.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Lee un fichero sin usar buffer y muestra su contenido por consola.
     *
     * @param ruta Ruta del fichero
     */
    public static void leerSinBuffer(String ruta) {
        try (FileReader fr = new FileReader(ruta)) {
            int c;
            System.out.println("\nLeyendo sin buffer:");
            while ((c = fr.read()) != -1) {
                System.out.print((char) c);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Lee un fichero usando buffer y muestra su contenido por consola.
     *
     * @param ruta Ruta del fichero
     */
    public static void leerConBuffer(String ruta) {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(ruta), "UTF-8"))) {
            String linea;
            System.out.println("\n\nLeyendo con buffer:");
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
