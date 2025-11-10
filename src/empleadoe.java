import java.util.Scanner;

public class empleadoe extends Empleado {
    private double honorarioHora;
    private String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Honorario por hora: "); honorarioHora = Double.parseDouble(sc.nextLine());
        System.out.print("Fecha término del contrato: "); fechaTerminoContrato = sc.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Honorario por hora: " + honorarioHora);
        System.out.println("Fecha término contrato: " + fechaTerminoContrato);
        System.out.println("-------------------------------------");
    }
}
