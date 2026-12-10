package entorno.ProyectoPOO.codigo;

import java.util.ArrayList;
import java.util.List;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private List<ProyectoSoftware> listaProyectos = new ArrayList<>();

    public ProjectManager(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plus) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusGestion = plus;
    }

    public void agregarProyecto(ProyectoSoftware p) {
        listaProyectos.add(p);
    }

    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusGestion);
    }

    public void mostrarFicha() {
        System.out.println("  [PM] " + nombre + " | Proyectos: " + listaProyectos.size());
    }

    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    public void aprobarPresupuesto() {
        System.out.println(nombre + " aprueba el presupuesto.");
    }

    public void evaluarRiesgoProyecto() {
        System.out.println(nombre + " evalúa el riesgo del proyecto.");
    }
}