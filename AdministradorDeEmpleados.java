import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona una colección de objetos Empleado.
 */
public class AdministradorDeEmpleados {

    private List<Empleado> listaDeEmpleados;

    /**
     * Constructor del administrador.
     */
    public AdministradorDeEmpleados() {
        this.listaDeEmpleados = new ArrayList<>();
    }

    /**
     * Agrega un nuevo empleado al sistema.
     * @param empleado El objeto Empleado a agregar.
     */
    public void agregarEmpleado(Empleado empleado) {
        if (empleado != null) {
            this.listaDeEmpleados.add(empleado);
            System.out.println("EXITO: Empleado '" + empleado.getNombre() + "' agregado.");
        }
    }

    /**
     * Recorre todos los empleados y muestra su salario mensual.
     */
    public void calcularYMostrarSalarios() {
        System.out.println("\n--- Reporte de Salarios Mensuales ---");
        
        if (this.listaDeEmpleados.isEmpty()) {
            System.out.println("No hay empleados registrados en el sistema.");
            return;
        }

        for (Empleado emp : this.listaDeEmpleados) {
            System.out.println("Salario de " + emp.getNombre() + ": $" + emp.calcularSalarioMensual());
        }
    }

    /**
     * Recorre todos los empleados y muestra su información completa.
     */
    public void mostrarTodosLosEmpleados() {
        System.out.println("\n--- Lista Completa de Empleados ---");

        if (this.listaDeEmpleados.isEmpty()) {
            System.out.println("No hay empleados registrados en el sistema.");
            return;
        }

        for (Empleado emp : this.listaDeEmpleados) {
            emp.mostrarInformacion();
            System.out.println("-------------------------"); // Un separador
        }
    }
}