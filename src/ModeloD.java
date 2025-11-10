import java.util.*;

public class ModeloD {
    private HashMap<String, Pacientes> pacientes = new HashMap<>();
    private HashMap<String, Empleado> empleados = new HashMap<>();
    private HashMap<String, Medico> medicos = new HashMap<>();
    private ArrayList<Citas> citas = new ArrayList<>();

    public void registrarPersona(Pacientes p) { pacientes.put(p.getDni(), p); }
    public void registrarPersona(Empleado e) { empleados.put(e.getDni(), e); }
    public void registrarPersona(Medico m) { medicos.put(m.getDni(), m); }

    public void registrarCita(Citas c) { citas.add(c); }

    public Pacientes buscarPaciente(String dni) { return pacientes.get(dni); }
    public Medico buscarMedico(String nombre) {
        for (Medico m : medicos.values())
            if (m.getNombre().equalsIgnoreCase(nombre)) return m;
        return null;
    }

    public void imprimirPacientes() {
        for (Pacientes p : pacientes.values()) p.imprimirDatosPersona("");
    }

    public void imprimirEmpleados() {
        for (Empleado e : empleados.values()) e.imprimirDatosPersona("");
    }

    public void imprimirMedicos() {
        for (Medico m : medicos.values()) m.imprimirDatosPersona("");
    }

    public void imprimirCitas() {
        for (Citas c : citas) c.imprimirCita();
    }
}
