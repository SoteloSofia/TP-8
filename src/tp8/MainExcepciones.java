package tp8;

import java.util.Scanner;

public class MainExcepciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== TP 8 - Excepciones =====");
            System.out.println("1) División segura");
            System.out.println("2) Conversión de cadena a número");
            System.out.println("3) Lectura de archivo (finally clásico)");
            System.out.println("4) EdadInvalidaException (excepción personalizada)");
            System.out.println("5) Lectura de archivo (try-with-resources)");
            System.out.println("0) Salir");
            System.out.print("Elija una opción: ");

            String entrada = scanner.nextLine();

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    EjerciciosExcepciones.divisionSegura();
                    break;
                case 2:
                    EjerciciosExcepciones.conversionCadenaANumero();
                    break;
                case 3:
                    EjerciciosExcepciones.lecturaArchivoSimple();
                    break;
                case 4:
                    EjerciciosExcepciones.validarEdad();
                    break;
                case 5:
                    EjerciciosExcepciones.lecturaArchivoTryWithResources();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}
