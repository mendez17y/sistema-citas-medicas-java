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
                    registrarPaciente();
                    break;
                case 2:
                    asignarCita();
                    break;
                case 3:
                    recorrerPacientes();
                    break;
                case 4:
                    buscarPaciente();
                    break;
                case 5:
                    ordenarPacientes();
                    break;
                case 6:
                    mostrarMatrizCitas();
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

        // Actualización en vectores
        fechas[posicion] = fecha;
        horas[posicion] = hora;

        // Actualización en matriz
        matrizCitas[posicion][2] = fecha;
        matrizCitas[posicion][3] = hora;

        System.out.println("Cita asignada correctamente.");
    }

    public static void recorrerPacientes() {

        if (cantidad == 0) {
            System.out.println("No hay pacientes registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE PACIENTES ---");

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nPaciente: " + nombres[i]);
            System.out.println("Documento: " + documentos[i]);
            System.out.println("Fecha de cita: " + fechas[i]);
            System.out.println("Hora de cita: " + horas[i]);
        }
    }

    public static void buscarPaciente() {

        System.out.print("Ingrese el documento que desea buscar: ");
        String documento = sc.nextLine().trim();

        boolean encontrado = false;

        for (int i = 0; i < cantidad; i++) {
            if (documentos[i].equals(documento)) {
                System.out.println("\nPaciente encontrado.");
                System.out.println("Nombre: " + nombres[i]);
                System.out.println("Documento: " + documentos[i]);
                System.out.println("Fecha: " + fechas[i]);
                System.out.println("Hora: " + horas[i]);

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro el paciente.");
        }
    }

    public static void ordenarPacientes() {

        if (cantidad == 0) {
            System.out.println("No hay pacientes para ordenar.");
            return;
        }

        String[] nombresOrdenados = Arrays.copyOf(nombres, cantidad);
        Arrays.sort(nombresOrdenados);

        System.out.println("\n--- PACIENTES ORDENADOS ALFABETICAMENTE ---");

        for (int i = 0; i < nombresOrdenados.length; i++) {
            System.out.println((i + 1) + ". " + nombresOrdenados[i]);
        }

        System.out.println("Vector ordenado: " + Arrays.toString(nombresOrdenados));
    }

    public static void mostrarMatrizCitas() {

        if (cantidad == 0) {
            System.out.println("La matriz de citas esta vacia.");
            return;
        }

        System.out.println("\n--- MATRIZ CONSOLIDADA DE CITAS ---");
        System.out.println("Documento\t| Nombre\t| Fecha\t\t| Hora");
        System.out.println("--------------------------------------------------------");

        for (int i = 0; i < cantidad; i++) {
            for (int j = 0; j < matrizCitas[i].length; j++) {
                System.out.print(matrizCitas[i][j] + "\t\t| ");
            }
            System.out.println();
        }
    }
}
