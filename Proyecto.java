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

    public static void registrarPaciente() {

        if (cantidad == nombres.length) {
            int nuevoTamano = nombres.length + 5;
            nombres = Arrays.copyOf(nombres, nuevoTamano);
            documentos = Arrays.copyOf(documentos, nuevoTamano);
            fechas = Arrays.copyOf(fechas, nuevoTamano);
            horas = Arrays.copyOf(horas, nuevoTamano);
            matrizCitas = Arrays.copyOf(matrizCitas, nuevoTamano);
            for (int i = cantidad; i < nuevoTamano; i++) {
                matrizCitas[i] = new String[4];
            }
        }

        System.out.print("Ingrese el nombre del paciente: ");
        String nombre = sc.nextLine().trim();

        System.out.print("Ingrese el documento: ");
        String documento = sc.nextLine().trim();

        if (nombre.isEmpty() || documento.isEmpty()) {
            System.out.println("Error: El nombre y el documento no pueden estar vacios.");
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            if (documentos[i].equals(documento)) {
                System.out.println("El paciente ya esta registrado.");
                return;
            }
        }

        
        nombres[cantidad] = nombre;
        documentos[cantidad] = documento;
        fechas[cantidad] = "Sin cita";
        horas[cantidad] = "Sin cita";

        
        matrizCitas[cantidad][0] = documento;
        matrizCitas[cantidad][1] = nombre;
        matrizCitas[cantidad][2] = "Sin cita";
        matrizCitas[cantidad][3] = "Sin cita";

        cantidad++;

        System.out.println("Paciente registrado correctamente.");
    }

    public static void asignarCita() {

        System.out.print("Ingrese el documento del paciente: ");
        String documento = sc.nextLine().trim();

        int posicion = -1;

        for (int i = 0; i < cantidad; i++) {
            if (documentos[i].equals(documento)) {
                posicion = i;
                break;
            }
        }

        if (posicion == -1) {
            System.out.println("Paciente no encontrado.");
            return;
        }

        if (!fechas[posicion].equals("Sin cita")) {
            System.out.println("El paciente ya tiene una cita asignada.");
            return;
        }

        System.out.print("Ingrese la fecha (DD/MM/AAAA): ");
        String fecha = sc.nextLine().trim();

        System.out.print("Ingrese la hora (HH:MM): ");
        String hora = sc.nextLine().trim();

        if (fecha.isEmpty() || hora.isEmpty()) {
            System.out.println("Error: La fecha y la hora son obligatorias.");
            return;
        }

        for (int i = 0; i < cantidad; i++) {
            if (fechas[i].equals(fecha) && horas[i].equals(hora)) {
                System.out.println("Este horario ya esta ocupado.");
                return;
            }
        }


        fechas[posicion] = fecha;
        horas[posicion] = hora;


        matrizCitas[posicion][2] = fecha;
        matrizCitas[posicion][3] = hora;

        System.out.println("Cita asignada correctamente.");
    }
}

