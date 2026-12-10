import java.util.Scanner;
import java.util.Arrays;

public class Proyecto {

    static Scanner sc = new Scanner(System.in);

    
    static String[] nombres = new String[5];
    static String[] documentos = new String[5];
    static String[] fechas = new String[5];
    static String[] horas = new String[5];

    static String[][] matrizCitas = new String[5][4];

    static int cantidad = 0;

    public static void main(String[] args) {

        int opcion = 0;

        do {
            System.out.println("\n=== SISTEMA DE CITAS MEDICAS ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Asignar cita medica");
            System.out.println("3. Mostrar pacientes y citas");
            System.out.println("4. Buscar paciente");
            System.out.println("5. Ordenar pacientes");
            System.out.println("6. Ver tabla consolidada (Matriz)");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opcion: ");

            if (!sc.hasNextInt()) {
                System.out.println("Error: Por favor ingrese un numero valido.");
                sc.nextLine();
                continue;
            }

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Funcion registrarPaciente en desarrollo...");
                    break;
                case 2:
                    System.out.println("Funcion asignarCita en desarrollo...");
                    break;
                case 3:
                    System.out.println("Funcion recorrerPacientes en desarrollo...");
                    break;
                case 4:
                    System.out.println("Funcion buscarPaciente en desarrollo...");
                    break;
                case 5:
                    System.out.println("Funcion ordenarPacientes en desarrollo...");
                    break;
                case 6:
                    System.out.println("Funcion mostrarMatrizCitas en desarrollo...");
                    break;
                case 7:
                    System.out.println("Gracias por utilizar el sistema.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 7);
    }
}
