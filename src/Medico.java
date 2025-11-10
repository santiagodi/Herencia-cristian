import java.util.Scanner;

public class Medico extends EmpleadoP {
    private String especialidad;
    private String numConsultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Especialidad: "); especialidad = sc.nextLine();
        System.out.print("Número de consultorio: "); numConsultorio = sc.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + numConsultorio);
        System.out.println("-------------------------------------");
    }

    public String getNombre() { return nombre; }
}
