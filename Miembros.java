import java.util.ArrayList;

public class Miembros {
    private String nombre;
    private int edad;
    private String membresia;
    private String nivelCondicionFisica;
    private ArrayList<Rutinas> rutinasAsignadas;
    
    public Miembros(String nombre, int edad, String membresia, String nivelCondicionFisica) {
        this.nombre = nombre;
        this.edad = edad;
        this.membresia = membresia;
        this.nivelCondicionFisica = nivelCondicionFisica;
        this.rutinasAsignadas = new ArrayList<>();
    }

    public void asignarRutina(Rutinas rutina) {
        if(!rutinasAsignadas.contains(rutina)) {
            rutinasAsignadas.add(rutina);
        }
    }
    
    public String getNombre() {
        return nombre;
    }
    public int getEdad() {
        return edad;
    }
    public String getMembresia() {
        return membresia;
    }
    public String getNivelCondicionFisica() {
        return nivelCondicionFisica;
    }
    public ArrayList<Rutinas> getRutinasAsignadas() {
        return rutinasAsignadas;
    }
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Edad: " + edad + ", Membresía: " + membresia + ", Nivel de Condición Física: " + nivelCondicionFisica;
    }
}
