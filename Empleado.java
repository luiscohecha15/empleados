/**
 * Clase que representa la entidad Empleado.
 * Contiene la información y el comportamiento básico de un empleado.
 */
public class Empleado {

    private String nombre;
    private int edad;
    private double salarioBase;

    /**
     * Constructor para crear una nueva instancia de Empleado.
     */
    public Empleado(String nombre, int edad, double salarioBase) {
        this.nombre = nombre;
        this.edad = edad;
        this.salarioBase = salarioBase;
    }

    /**
     * Calcula el salario mensual del empleado.
     * (KISS/YAGNI: Sigue siendo el salario base por ahora).
     * @return El salario mensual calculado.
     */
    public double calcularSalarioMensual() {
        // Lógica futura de bonos/deducciones iría aquí.
        return this.salarioBase;
    }

    /**
     * Muestra la información del empleado por consola.
     */
    public void mostrarInformacion() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
        // DRY: Usamos nuestro propio método de cálculo
        System.out.println("Salario Mensual: $" + this.calcularSalarioMensual());
    }

    // Getters (necesarios para el administrador)
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getSalarioBase() {
        return salarioBase;
    }
}