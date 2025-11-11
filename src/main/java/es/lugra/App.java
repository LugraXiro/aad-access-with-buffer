package es.lugra;

public class App 
{
    public static void main(String[] args) {
        String ruta = "texto.txt";
        String contenido = "Ejemplo de acceso a fichero con y sin buffer.\n"
                         + "Esta línea sirve para comparar el rendimiento.".repeat(10);

        System.out.println("\n\n\n");
        // 1. Escribir de ambas formas
        System.out.println("\n\n=== SIN BUFFER ===");
        long inicio = System.currentTimeMillis();
        EjercicioBuffer.escribirSinBuffer(ruta, contenido);
        EjercicioBuffer.leerSinBuffer(ruta);
        long fin = System.currentTimeMillis();
        System.out.println("\n\nTiempo sin buffer: " + (fin - inicio) + " ms");


        // 2. Leer de ambas formas
        System.out.println("\n\n=== CON BUFFER ===");
        long inicio2 = System.currentTimeMillis();
        EjercicioBuffer.escribirConBuffer("texto_buffer.txt", contenido);
        EjercicioBuffer.leerConBuffer("texto_buffer.txt");
        long fin2 = System.currentTimeMillis();
        System.out.println("\nTiempo con buffer: " + (fin2 - inicio2) + " ms");

        System.out.println("\n");
    }
}
