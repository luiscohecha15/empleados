import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal para ejecutar la aplicación de consola interactiva.
 * Punto de entrada del programa.
 */
public class Main {

    // Creamos el administrador y el scanner como estáticos
    // para que sean accesibles durante todo el ciclo de vida del main.
    private static AdministradorDeEmpleados admin = new AdministradorDeEmpleados();
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Método main: se ejecuta al iniciar el programa.
     */
    public static void main(String[] args) {
        
        System.out.println("=== Bienvenido al Sistema de Gestión de Empleados ===");
        
        boolean salir = false;

        // Bucle principal del menú
        while (!salir) {
            mostrarMenu();
            
            try {
                int opcion = scanner.nextInt();
                
                switch (opcion) {
                    case 1:
                        // Opción 1: Agregar Empleado
                        agregarNuevoEmpleado();
                        break;
                    case 2:
                        // Opción 2: Mostrar todos los empleados (info completa)
                        admin.mostrarTodosLosEmpleados();
                        break;
                    case 3:
                        // Opción 3: Mostrar solo salarios
                        admin.calcularYMostrarSalarios();
                        break;
                    case 4:
                        // Opción 4: Salir
                        salir = true;
                        System.out.println("Gracias por usar el sistema. ¡Adiós!");
                        break;
                    default:
                        System.out.println("Opción no válida. Por favor, intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                // Captura si el usuario escribe letras en lugar de números
                System.out.println("ERROR: Debe ingresar un número.");
                scanner.next(); // Limpia el buffer del scanner
            }
        }
        
        // Buena práctica: cerrar el scanner al salir del programa
        scanner.close();
    }

    /**
     * Muestra el menú de opciones en la consola.
     * (Principio DRY: No repetimos este texto en el bucle)
     */
    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Agregar nuevo empleado");
        System.out.println("2. Mostrar información de todos los empleados");
        System.out.println("3. Calcular y mostrar salarios de todos");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Método ayudante (helper) para contener la lógica de agregar un empleado.
     * Pide los datos al usuario y crea el objeto.
     */
    private static void agregarNuevoEmpleado() {
        try {
            // Limpieza IMPORTANTE del buffer del scanner
            // Después de un nextInt(), queda un "enter" (newline) pendiente.
            // nextLine() lo consumiría y se saltaría la pregunta del nombre.
            // Por eso, lo consumimos primero.
            scanner.nextLine(); 

            System.out.println("\n--- Agregar Nuevo Empleado ---");
            
            System.out.print("Ingrese el nombre: ");
            String nombre = scanner.nextLine();
            
            System.out.print("Ingrese la edad: ");
            int edad = scanner.nextInt();
            
            System.out.print("Ingrese el salario base mensual: ");
            double salarioBase = scanner.nextDouble();
            
            // Creamos el objeto con los datos recibidos
            Empleado nuevoEmpleado = new Empleado(nombre, edad, salarioBase);
            
            // Usamos el administrador para guardarlo
            admin.agregarEmpleado(nuevoEmpleado);

        } catch (InputMismatchException e) {
            System.out.println("ERROR: Datos inválidos. Edad debe ser un número y salario debe ser un número.");
            scanner.next(); // Limpia el buffer
        }
    }
}