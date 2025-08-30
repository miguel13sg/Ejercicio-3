import java.util.ArrayList;

public class Controlador {
    private ArrayList<Miembros> miembros;
    private ArrayList<Entrenadores> entrenadores;
    private ArrayList<Rutinas> rutinas;

    public Controlador() {
        this.miembros = new ArrayList<>();
        this.entrenadores = new ArrayList<>();
        this.rutinas = new ArrayList<>();
    }

    public ArrayList<Miembros> obtenerClientes()
    {
        return miembros;
    }

    public ArrayList<Entrenadores> obtenerEntrenadores()
    {
        return entrenadores;
    }
    public ArrayList<Rutinas> obtenerRutinas()
    {
        return rutinas;
    }
    public boolean crearCliente(String nombre, int edad, String membresia, String nivelCondicionFisica)
    {
        for(Miembros miembro : miembros)
        {
            if(miembro.getNombre().equalsIgnoreCase(nombre))
            {
                return false; // Cliente ya existe
            }
        }
        miembros.add(new Miembros(nombre, edad, membresia, nivelCondicionFisica));
        return true;
    }
    public boolean crearEntrenador(String nombre, String especialidad, int añosExperiencia)
    {
        for(Entrenadores entrenador : entrenadores)
        {
            if(entrenador.getNombre().equalsIgnoreCase(nombre))
            {
                return false; // Entrenador ya existe
            }
        }
        entrenadores.add(new Entrenadores(nombre, especialidad, añosExperiencia));
        return true;
    }
    public boolean crearRutina(String ejercicio, int repeticiones, String nivelDificultad, String maquina)
    {
        for(Rutinas rutina : rutinas)
        {
            if(rutina.getEjercicio().equalsIgnoreCase(ejercicio)&&rutina.getRepeticiones() == repeticiones && rutina.getNivelDificultad().equalsIgnoreCase(nivelDificultad) && rutina.getMaquina().equalsIgnoreCase(maquina))
            {
                return false; // Rutina ya existe
            }
        }
        rutinas.add(new Rutinas(ejercicio, repeticiones, nivelDificultad, maquina));
        return true;
    }
    public String obtenerInfoCliente(String nombre)
    {
        for(Miembros miembro : miembros)
        {
            if(miembro.getNombre().equalsIgnoreCase(nombre))
            {
                return miembro.toString();
            }
        }
        return "Cliente no encontrado.";
    }
    public String obtenerInfoEntrenador(String name)
    {
        for(Entrenadores entrenador : entrenadores)
        {
            if(entrenador.getNombre().equalsIgnoreCase(name))
            {
                return entrenador.toString();
            }
        }
        return "Entrenador no encontrado.";
    }
    public String obtenerEntrenadorCargado()
    {
        Entrenadores cargado = null;
        int max = 0;
        for(Entrenadores entrenador : entrenadores)
        {
            if(entrenador.getClientesAsignados().size() > max)
            {
                max = entrenador.getClientesAsignados().size();
                cargado = entrenador;
            }
        }
        return cargado != null ? "El entrenador con más clientes asignados es: " + cargado.toString() + " con " + max + " clientes." : "No hay entrenadores disponibles.";
    }
    public int obtenerRutinasActivas()
    {
        return rutinas.size();
    }
    public String rutinaMasPracticantes()
    {
        Rutinas rutinaMasPopular = null;
        int maxPracticantes = 0;

        for(Rutinas rutina : rutinas)
        {
            int contador = 0;
            for(Miembros miembro : miembros)
            {
                if(miembro.getRutinasAsignadas().contains(rutina))
                {
                    contador++;
                }
            }
            if(contador > maxPracticantes)
            {
                maxPracticantes = contador;
                rutinaMasPopular = rutina;
            }
        }
        if(rutinaMasPopular != null)
        {
            return "La rutina más practicada es: " + rutinaMasPopular.toString() + " con " + maxPracticantes + " practicantes.";
        }
        else
        {
            return "No hay rutinas asignadas.";
        }
    }
    public boolean asignarClienteAEntrenador(String nombreEntrenador, String nombreCliente)
    {
        Entrenadores entrenadorEncontrado = null;
        Miembros clienteEncontrado = null;

        for(Entrenadores entrenador : entrenadores)
        {
            if(entrenador.getNombre().equalsIgnoreCase(nombreEntrenador))
            {
                entrenadorEncontrado = entrenador;
                break;
            }
        }
        for(Miembros miembro : miembros)
        {
            if(miembro.getNombre().equalsIgnoreCase(nombreCliente))
            {
                clienteEncontrado = miembro;
                break;
            }
        }
        if(entrenadorEncontrado != null && clienteEncontrado != null)
        {
            entrenadorEncontrado.asignarCliente(clienteEncontrado);
            return true;
        }
        return false; // Entrenador o cliente no encontrado
    }
    public boolean asignarRutinaACliente(String nombre, String ejercicio, int repeticiones, String nivelDificultad, String maquina)
    {
        Miembros clienteEncontrado = null;
        Rutinas rutinaEncontrada = null;

        for(Miembros miembro : miembros)
        {
            if(miembro.getNombre().equalsIgnoreCase(nombre))
            {
                clienteEncontrado = miembro;
                break;
            }
        }
        for(Rutinas rutina : rutinas)
        {
            if(rutina.getEjercicio().equalsIgnoreCase(ejercicio) && rutina.getRepeticiones() == repeticiones && rutina.getNivelDificultad().equalsIgnoreCase(nivelDificultad) && rutina.getMaquina().equalsIgnoreCase(maquina))
            {
                rutinaEncontrada = rutina;
                break;
            }
        }
        if(clienteEncontrado != null && rutinaEncontrada != null)
        {
            clienteEncontrado.asignarRutina(rutinaEncontrada);
            return true;
        }
        return false; // Cliente o rutina no encontrado
    }
}
