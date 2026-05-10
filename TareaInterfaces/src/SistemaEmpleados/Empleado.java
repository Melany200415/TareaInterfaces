package SistemaEmpleados;

 abstract public class Empleado {

    private String nombre;
    private int id;
    private double horasTrabajadas;

    public Empleado(String nombre, int id, double horasTrabajadas) {
        this.nombre = nombre;
        this.id = id;
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public abstract double calcularSalario();

    public void mostrarInfo() {
        System.out.println("-------------------------------------");
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.println("Salario: " + calcularSalario());
    }
}
