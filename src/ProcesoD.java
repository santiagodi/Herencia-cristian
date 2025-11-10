import java.util.Scanner;
public class ProcesoD {
    private ModeloD datos = new ModeloD();
    private Scanner sc = new Scanner(System.in);

    public ProcesoD() {
        menuPrincipal();
    }

    public void menuPrincipal() {
        int op;
        do {
            System.out.println("\n=== SISTEMA HOSPITAL ===");
            System.out.println("1. Registrar Paciente");
            System.out.println("2. Registrar Empleado");
            System.out.println("3. Registrar Médico");
            System.out.println("4. Registrar Cita Médica");
            System.out.println("5. Imprimir Información");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            op = Integer.parseInt(sc.nextLine());
            switch (op) {
                case 1 -> registrarPaciente();
                case 2 -> registrarEmpleado();
                case 3 -> registrarMedico();
                case 4 -> registrarCita();
                case 5 -> menuImpresion();
            }
        } while (op != 0);
    }

    private void registrarPaciente() {
        Pacientes p = new Pacientes();
        p.registrarDatos();
        datos.registrarPersona(p);
    }

    private void registrarEmpleado() {
        System.out.println("1. Empleado por Planilla\n2. Empleado Eventual");
        int tipo = Integer.parseInt(sc.nextLine());
        if (tipo == 1) {
            EmpleadoP ep = new EmpleadoP();
            ep.registrarDatos();
            datos.registrarPersona(ep);
        } else {
            empleadoe ee = new empleadoe();
            ee.registrarDatos();
            datos.registrarPersona(ee);
        }
    }

    private void registrarMedico() {
        Medico m = new Medico();
        m.registrarDatos();
        datos.registrarPersona(m);
    }

    private void registrarCita() {
        System.out.print("DNI del paciente: ");
        String dni = sc.nextLine();
        Pacientes p = datos.buscarPaciente(dni);
        if (p == null) {
            System.out.println("Paciente no encontrado.");
            return;
        }
        System.out.print("Nombre del médico: ");
        String nombre = sc.nextLine();
        Medico m = datos.buscarMedico(nombre);
        if (m == null) {
            System.out.println("Médico no encontrado.");
            return;
        }
        System.out.print("Fecha de cita: "); String fecha = sc.nextLine();
        System.out.print("Hora de cita: "); String hora = sc.nextLine();
        System.out.print("Motivo: "); String motivo = sc.nextLine();

        Citas c = new Citas(p, m, fecha, hora, motivo);
        datos.registrarCita(c);
    }

    private void menuImpresion() {
        System.out.println("\n1. Pacientes\n2. Empleados\n3. Médicos\n4. Citas");
        int op = Integer.parseInt(sc.nextLine());
        switch (op) {
            case 1 -> datos.imprimirPacientes();
            case 2 -> datos.imprimirEmpleados();
            case 3 -> datos.imprimirMedicos();
            case 4 -> datos.imprimirCitas();
        }
    }
}
