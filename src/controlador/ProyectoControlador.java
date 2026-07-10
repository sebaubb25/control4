package controlador;

import excepciones.ProyectoException;
import modelo.Persona;
import modelo.Proyecto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProyectoControlador {
    private static ProyectoControlador instance=null;
    private final List<Persona> personas;
    private final List<Proyecto> proyectos;

    private ProyectoControlador() {
        personas = new ArrayList<>();
        proyectos = new ArrayList<>();
    }

    public static ProyectoControlador getInstance() {
        if (instance == null) {
            instance = new ProyectoControlador();
        }
        return instance;
    }

    public void createPersona(String rut, String nombre) throws ProyectoException {
        // Precondición: rut y nombre contienen caracteres y estos no son solo espacios
        if (findPersona(rut).isEmpty()) {
            personas.add(new Persona(rut,nombre));
        } else throw new ProyectoException("Ya existe una persona con el rut dado");
    }

    public void createProyecto(int id, String detalle, long monto) throws ProyectoException {
        // Precondición: id>0, detalle contiene caracteres y estos no son solo espacios, monto>0
        if (findProyecto(id).isEmpty()) {
            proyectos.add(new Proyecto(id,detalle,monto));
        } else throw new ProyectoException("Ya existe un proyecto con el id dado");
    }

    public void createTarea(int idTarea, String descripcion, int duracion, int idProyecto,
                            String rutPersona) throws ProyectoException {
        // Precondición: idTarea>0, duracion>0, idProyecto>0
        // Precondicion: descripcion y rutPersona contienen caracteres y estos no son solo espacios
        Optional<Persona> personaOptional = findPersona(rutPersona);
        Optional<Proyecto> proyectoOptional = findProyecto(idProyecto);
        if (personaOptional.isPresent()) {
            if (proyectoOptional.isPresent()) {
                if (!proyectoOptional.get().addTarea(idTarea, descripcion, duracion, personaOptional.get())) {
                    throw new ProyectoException("Ya existe una tarea en el proyecto con el id dado");
                }
            } else throw new ProyectoException("No existe un proyecto con el id dado");
        } else throw new ProyectoException("No existe una persona con el rut dado");
    }

    public void createDatosParaPrueba() {
        try {
            createPersona("11.111.111-1","Juan Salas");
            createPersona("22.222.222-2", "Laura Barra");
            createProyecto(10,"Sistema de Carga de Trabajo", 12600000L);
            createTarea(101,"Define Modelo Proceso",45,10,"22.222.222-2");
            createTarea(102,"Define MER",60,10,"11.111.111-1");
            createTarea(103,"Define Modelo Diagrama de Clases",45,10,"22.222.222-2");
        } catch (ProyectoException e) {
            throw new RuntimeException(e);
        }
    }

    private Optional<Persona> findPersona(String rut) {
        return personas.stream().filter(persona -> persona.getRut().equalsIgnoreCase(rut)).findFirst();
    }

    private Optional<Proyecto> findProyecto(int id) {
        return proyectos.stream().filter(proyecto -> proyecto.getId()==id).findFirst();
    }

    public String[][] listPersonasYSusTareasDeProyecto(int idProyecto) throws ProyectoException {

        Optional<Proyecto> proyectoOptional = findProyecto(idProyecto);

        if (proyectoOptional.isEmpty()) {
            throw new ProyectoException("No existe un proyecto con ese id");
        }

        Proyecto proyecto = proyectoOptional.get();
        Persona[] personas = proyecto.getPersonasQueRealizanTareas();

        String[][] matriz = new String[personas.length][5];

        int duracionProyecto = proyecto.getDuracionTotalTareasDefinidas();

        for (int i = 0; i < personas.length; i++) {

            Persona persona = personas[i];

            int minutos = persona.getDuracionTotalTareasRealizadas(proyecto);

            int horas = minutos / 60;
            int minutosRestantes = minutos % 60;

            String tiempo = String.format("%01d:%02d", horas, minutosRestantes);

            double porcentaje = (double) minutos * 100 / duracionProyecto;

            long monto = Math.round(proyecto.getMonto() * porcentaje / 100.0);

            matriz[i][0] = persona.getRut();
            matriz[i][1] = persona.getNombre();
            matriz[i][2] = tiempo;
            matriz[i][3] = String.format("%.2f%%", porcentaje);
            matriz[i][4] = String.valueOf(monto);
        }
        return matriz;
    }
}
