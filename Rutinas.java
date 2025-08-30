public class Rutinas {
    private String ejercicio;
    private int repeticiones;
    private String nivelDificultad;
    private String maquina;

    public Rutinas(String ejercicio, int repeticiones, String nivelDificultad, String maquina) {
        this.ejercicio = ejercicio;
        this.repeticiones = repeticiones;
        this.nivelDificultad = nivelDificultad;
        this.maquina = maquina;
    }

    public String getEjercicio() {
        return ejercicio;
    }
    public int getRepeticiones() {
        return repeticiones;
    }
    public String getNivelDificultad() {
        return nivelDificultad;
    }
    public String getMaquina() {
        return maquina;
    }
    @Override
    public String toString() {
        return "Ejercicio: " + ejercicio + ", Repeticiones: " + repeticiones + ", Nivel de Dificultad: " + nivelDificultad + ", Máquina: " + maquina;
    }
}
