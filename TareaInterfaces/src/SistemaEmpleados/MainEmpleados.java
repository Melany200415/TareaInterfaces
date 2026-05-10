package SistemaEmpleados;

public class MainEmpleados {

    public static void main(String[] args) {

        Empleado[] empleados = {
                new EmpleadoPorHora("Melany", 1753091436, 40, 5),
                new EmpleadoPorHora("Brillith", 1523262223, 35, 6),
                new EmpleadoFijo("Carlos", 1753325496, 800),
                new EmpleadoFijo("María", 1445893615, 900),
                new EmpleadoComision("Pedro", 1459862345, 500, 10, 3000),
                new EmpleadoComision("Sofía", 1562581698, 600, 12, 4000)
        };

        for (Empleado e : empleados) {
            e.mostrarInfo();

            if (e instanceof Bonificable b) {
                System.out.println("Bono: " + b.calcularBono());
            }

            System.out.println("-----------------------------------");
        }
    }
}
