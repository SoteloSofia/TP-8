package tp8;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class EjerciciosExcepciones {

    private static Scanner scanner = new Scanner(System.in);

    /*
     * 1. División segura
     * Solicitar dos números y dividirlos.
     * Manejar ArithmeticException si el divisor es cero.
     */
    public static void divisionSegura() {
        try {
            System.out.print("Ingrese el primer número (dividendo): ");
            int a = Integer.parseInt(scanner.nextLine());

            System.out.print("Ingrese el segundo número (divisor): ");
            int b = Integer.parseInt(scanner.nextLine());

            int resultado = a / b;
            System.out.println("Resultado = " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números enteros válidos.");
        }
    }

    /*
     * 2. Conversión de cadena a número
     * Leer texto del usuario e intentar convertirlo a int.
     * Manejar NumberFormatException si no es válido.
     */
    public static void conversionCadenaANumero() {
        System.out.print("Ingrese un número (como texto): ");
        String texto = scanner.nextLine();

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("El número ingresado es: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + texto + "' no es un número entero válido.");
        }
    }

    /*
     * 3. Lectura de archivo
     * Leer un archivo de texto y mostrarlo.
     * Manejar FileNotFoundException si el archivo no existe.
     */
    public static void lecturaArchivoSimple() {
        System.out.print("Ingrese la ruta del archivo a leer (ej: datos.txt): ");
        String ruta = scanner.nextLine();

        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(ruta));
            String linea;
            System.out.println("Contenido del archivo:");
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: El archivo '" + ruta + "' no existe.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        } finally {
            // Cierro el recurso en el finally (forma clásica)
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    System.out.println("Error al cerrar el archivo.");
                }
            }
        }
    }

    /*
     * 4. Excepción personalizada EdadInvalidaException
     * Lanzarla si la edad es menor a 0 o mayor a 120.
     * Capturarla y mostrar mensaje.
     */
    public static void validarEdad() {
        System.out.print("Ingrese su edad: ");
        String texto = scanner.nextLine();

        try {
            int edad = Integer.parseInt(texto);
            verificarEdad(edad);
            System.out.println("Edad válida: " + edad);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número entero.");
        } catch (EdadInvalidaException e) {
            System.out.println("Edad inválida: " + e.getMessage());
        }
    }

    // Método auxiliar que lanza la excepción personalizada
    private static void verificarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("La edad debe estar entre 0 y 120.");
        }
    }

    /*
     * 5. Uso de try-with-resources
     * Leer un archivo con BufferedReader usando try-with-resources.
     * Manejar IOException correctamente.
     */
    public static void lecturaArchivoTryWithResources() {
        System.out.print("Ingrese la ruta del archivo a leer con try-with-resources: ");
        String ruta = scanner.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            System.out.println("Contenido del archivo (try-with-resources):");
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: El archivo '" + ruta + "' no existe.");
        } catch (IOException e) {
            System.out.println("Error de E/S al leer el archivo: " + e.getMessage());
        }
    }
}
