import java.util.ArrayList;
import java.util.Scanner;

public class Pacientes extends Personas {
    private String numHistoriaClinica, sexo, grupoSanguineo;
    private ArrayList<String> alergias = new ArrayList<>();

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de historia clínica: ");
        numHistoriaClinica = sc.nextLine();
        System.out.print("Sexo: ");
        sexo = sc.nextLine();
        System.out.print("Grupo sanguíneo: ");
        grupoSanguineo = sc.nextLine();

        System.out.print("¿Es alérgico a algún medicamento? (S/N): ");
        if (sc.nextLine().equalsIgnoreCase("S")) {
            System.out.print("Ingrese medicamento: ");
            alergias.add(sc.nextLine());
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Historia clínica: " + numHistoriaClinica);
        System.out.println("Sexo: " + sexo + ", Grupo sanguíneo: " + grupoSanguineo);
        System.out.println("Alergias: " + (alergias.isEmpty() ? "Ninguna" : alergias));
        System.out.println("-------------------------------------");
    }
}
