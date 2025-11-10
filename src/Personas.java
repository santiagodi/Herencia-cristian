import java.util.Scanner;

public class Personas {
    protected String dni, nombre, apellido, fechaNacimiento, direccion, ciudad;

    public void registrarDatos() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== REGISTRO DE PERSONA ===");
        System.out.print("DNI: "); dni = sc.nextLine();
        System.out.print("Nombre: "); nombre = sc.nextLine();
        System.out.print("Apellido: "); apellido = sc.nextLine();
        System.out.print("Fecha de nacimiento: "); fechaNacimiento = sc.nextLine();
        System.out.print("Dirección: "); direccion = sc.nextLine();
        System.out.print("Ciudad: "); ciudad = sc.nextLine();
    }

    public void imprimirDatosPersona(String datos) {
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);
        System.out.println("Dirección: " + direccion + ", Ciudad: " + ciudad);
    }

    public String getDni() { return dni; }
}
