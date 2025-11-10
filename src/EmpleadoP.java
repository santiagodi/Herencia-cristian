import java.util.Scanner;

public class EmpleadoP extends Empleado {
    protected double salarioMensual, porcentajeHoraExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Salario mensual: "); salarioMensual = Double.parseDouble(sc.nextLine());
        System.out.print("Porcentaje adicional por hora extra: "); porcentajeHoraExtra = Double.parseDouble(sc.nextLine());
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Salario mensual: " + salarioMensual);
        System.out.println("Porcentaje hora extra: " + porcentajeHoraExtra);
    }
}
