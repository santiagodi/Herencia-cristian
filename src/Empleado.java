import java.util.Scanner;

public class Empleado extends Personas {
    protected String codigoEmpleado, area, cargo, fechaIngreso;
    protected int horasExtras;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Código empleado: "); codigoEmpleado = sc.nextLine();
        System.out.print("Área: "); area = sc.nextLine();
        System.out.print("Cargo: "); cargo = sc.nextLine();
        System.out.print("Fecha de ingreso: "); fechaIngreso = sc.nextLine();
        System.out.print("Horas extras: "); horasExtras = Integer.parseInt(sc.nextLine());
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Código empleado: " + codigoEmpleado);
        System.out.println("Área: " + area + ", Cargo: " + cargo);
        System.out.println("Fecha de ingreso: " + fechaIngreso + ", Horas extras: " + horasExtras);
    }
}
