public class Citas {
    private Pacientes paciente;
    private Medico medico;
    private String fecha, hora, motivo;

    public Citas(Pacientes p, Medico m, String fecha, String hora, String motivo) {
        this.paciente = p;
        this.medico = m;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
    }

    public void imprimirCita() {
        System.out.println("\n=== CITA MÉDICA ===");
        System.out.println("Paciente: " + paciente.nombre + " " + paciente.apellido);
        System.out.println("Médico: " + medico.getNombre() + " " + medico.apellido);
        System.out.println("Fecha: " + fecha + " | Hora: " + hora);
        System.out.println("Motivo: " + motivo);
    }
}
