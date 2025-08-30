import java.util.ArrayList;

public class Entrenadores {
    private String nombre;
    private String especialidad;
    private int añosExperiencia;
    private ArrayList<Miembros> clientesAsignados;

    public Entrenadores(String nombre, String especialidad, int añosExperiencia) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.añosExperiencia = añosExperiencia;
        this.clientesAsignados = new ArrayList<>();
    }
    public void asignarCliente(Miembros cliente) {
        if(!clientesAsignados.contains(cliente)) {
            clientesAsignados.add(cliente);
        }
    }
    public String getNombre() {
        return nombre;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public int getAñosExperiencia() {
        return añosExperiencia;
    }
    public ArrayList<Miembros> getClientesAsignados() {
        return clientesAsignados;
    }
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Especialidad: " + especialidad + ", Años de Experiencia: " + añosExperiencia;
    }
}
