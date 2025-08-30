import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Controlador controlador = new Controlador();
        int opcion = 0;
        // Menú principal
        System.out.println("Bienvenido al sistema de gestión del gimnasio");
        while(opcion != 11)
        {
            System.out.println("Menú Principal");
            System.out.println("1. Registrar nuevo cliente");
            System.out.println("2. Registrar nuevo entrenador");
            System.out.println("3. Registrar nueva rutina");
            System.out.println("4. Obtener información de un cliente por nombre");
            System.out.println("5. Obtener información de un entrenador por nombre");
            System.out.println("6. Asignar cliente a un entrenador");
            System.out.println("7. Asignar rutina a un cliente");
            System.out.println("8. Ver entrenador con más clientes asignados");
            System.out.println("11. Ver número total de rutinas activas");
            System.out.println("10. Ver rutina con más practicantes");
            System.out.println("11. Salir");
            System.out.println("\nSeleccione una opción:");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea
            if(opcion == 1)
            {
                System.out.print("Ingrese el nombre del cliente: ");
                String nombre = scanner.nextLine();
                System.out.print("Ingrese la edad del cliente: ");
                int edad = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Ingrese el tipo de membresía (Básica, Premium, VIP): ");
                String membresia = scanner.nextLine();
                System.out.print("Ingrese el nivel de condición física (Principiante, Intermedio, Avanzado): ");
                String nivelCondicionFisica = scanner.nextLine();
                boolean creado = controlador.crearCliente(nombre, edad, membresia, nivelCondicionFisica);
                if(creado)
                {
                    System.out.println("Cliente creado exitosamente.");
                }
                else
                {
                    System.out.println("Error al crear el cliente. Intente de nuevo.");
                }
            }
            else if(opcion == 2)
            {
                System.out.print("Ingrese el nombre del entrenador: ");
                String name = scanner.nextLine();
                System.out.print("Ingrese la especialidad del entrenador: ");
                String especialidad = scanner.nextLine();
                System.out.print("Ingrese los años de experiencia del entrenador: ");
                int añosExperiencia = scanner.nextInt();
                boolean creado = controlador.crearEntrenador(name, especialidad, añosExperiencia);
                if(creado)
                {
                    System.out.println("Entrenador creado exitosamente.");
                }
                else
                {
                    System.out.println("Error al crear el entrenador. Intente de nuevo.");
                }
            }
            else if(opcion ==3)
            {
                System.out.print("Ingrese el nombre del ejercicio: ");
                String ejercicio = scanner.nextLine();
                System.out.print("Ingrese el número de repeticiones: ");
                int repeticiones = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Ingrese el nivel de dificultad (Fácil, Medio, Difícil): ");
                String nivelDificultad = scanner.nextLine();
                System.out.print("Ingrese la máquina o equipo necesario: ");
                String maquina = scanner.nextLine();
                boolean creado = controlador.crearRutina(ejercicio, repeticiones, nivelDificultad, maquina);
                if(creado)
                {
                    System.out.println("Rutina creada exitosamente.");
                }
                else
                {
                    System.out.println("Error al crear la rutina. Intente de nuevo.");
                }
            }
            else if(opcion == 4)
            {
                System.out.println("Ingrese el nombre del cliente: ");
                String name = scanner.nextLine();
                System.out.println(controlador.obtenerInfoCliente(name));
            }
            else if(opcion == 5)
            {
                System.out.println("Ingrese el nombre del entrenador: ");
                String name = scanner.nextLine();
                System.out.println(controlador.obtenerInfoEntrenador(name));
            }
            else if(opcion == 6)
            {
                System.out.print("Ingrese el nombre del entrenador: ");
                String nombreEntrenador = scanner.nextLine();
                System.out.print("Ingrese el nombre del cliente: ");
                String nombreCliente = scanner.nextLine();
                boolean asignado = controlador.asignarClienteAEntrenador(nombreEntrenador, nombreCliente);
                if(asignado)
                {
                    System.out.println("Cliente asignado al entrenador exitosamente.");
                }
                else
                {
                    System.out.println("Error al asignar el cliente. Verifique los nombres e intente de nuevo.");
                }
            }
            else if(opcion == 7)
            {
                System.out.print("Ingrese el nombre del cliente: ");
                String nombreCliente = scanner.nextLine();
                System.out.print("Ingrese el nombre del ejercicio de la rutina: ");
                String ejercicio = scanner.nextLine();
                System.out.print("Ingrese el número de repeticiones de la rutina: ");
                int repeticiones = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Ingrese el nivel de dificultad de la rutina (Fácil, Medio, Difícil): ");
                String nivelDificultad = scanner.nextLine();
                System.out.print("Ingrese la máquina o equipo necesario de la rutina: ");
                String maquina = scanner.nextLine();
                boolean asignado = controlador.asignarRutinaACliente(nombreCliente, ejercicio, repeticiones, nivelDificultad, maquina);
                if(asignado)
                {
                    System.out.println("Rutina asignada al cliente exitosamente.");
                }
                else
                {
                    System.out.println("Error al asignar la rutina. Verifique los datos e intente de nuevo.");
                }
            }
            else if(opcion ==8)
            {
                System.out.println(controlador.obtenerEntrenadorCargado());
            }
            else if(opcion == 9)
            {
                System.out.println(controlador.obtenerRutinasActivas());
            }
            else if(opcion == 10)
            {
                System.out.println("Rutinas Activas: " + controlador.rutinaMasPracticantes());
            }
            else if(opcion == 11)
            {
                System.out.println("Saliendo del sistema...");
                scanner.close();
            }
            else
            {
                System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
    }
}