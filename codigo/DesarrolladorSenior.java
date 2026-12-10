package entorno.ProyectoPOO.codigo;

import java.util.ArrayList;
import java.util.List;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private List<ProyectoSoftware> listaProyectos = new ArrayList<>();

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plus) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plus;
    }

    public void agregarProyecto(ProyectoSoftware p) {
        listaProyectos.add(p);
    }

    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusEspecialidad);
    }

    public void mostrarFicha() {
        System.out.println("  [SENIOR] " + nombre + " | Proyectos: " + listaProyectos.size());
    }

    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }
}