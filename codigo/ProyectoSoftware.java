package entorno.ProyectoPOO.codigo;

import java.util.ArrayList;
import java.util.List;

public class ProyectoSoftware {
    private String nombreProyecto;
    private String cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private List<Empleado> equipoTrabajo = new ArrayList<>();
    private List<Tarea> listaTareas = new ArrayList<>();

    public ProyectoSoftware(String nombre, String cliente, double presupuesto) {
        this.nombreProyecto = nombre;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuesto;
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public void agregarEmpleado(Empleado emp) {
        if (emp instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) emp;
            if (junior.getProyectoAsignado() != null) {
                System.out.println(
                        "⚠ BLOQUEO: El Junior " + junior.getNombre() + " ya tiene un proyecto. No se puede asignar.");
                return;
            }
            junior.setProyectoAsignado(this);
        } else if (emp instanceof DesarrolladorSenior) {
            ((DesarrolladorSenior) emp).agregarProyecto(this);
        } else if (emp instanceof ProjectManager) {
            ((ProjectManager) emp).agregarProyecto(this);
            this.managerResponsable = (ProjectManager) emp;
        }
        equipoTrabajo.add(emp);
    }

    public void agregarTarea(Tarea tarea) {
        listaTareas.add(tarea);
    }

    public double calcularCosteTotal() {
        double total = 0;
        for (Tarea t : listaTareas)
            total += t.calcularCosteTarea();
        return total;
    }

    public double calcularProgreso() {
        if (listaTareas.isEmpty())
            return 0.0;
        int finalizadas = 0;
        for (Tarea t : listaTareas) {
            if (t.getEstado().equals("Finalizada")) {
                finalizadas++;
            }
        }
        return (finalizadas * 100.0) / listaTareas.size();
    }

    public void generarInforme() {
        System.out.println("=== INFORME: " + nombreProyecto + " ===");
        System.out.println("Cliente: " + cliente);
        System.out.println("Manager: " + (managerResponsable != null ? managerResponsable.getNombre() : "Ninguno"));
        System.out.println("Equipo:");
        for (Empleado e : equipoTrabajo)
            e.mostrarFicha();
        System.out.println("Tareas:");
        for (Tarea t : listaTareas)
            System.out.println(t);
        System.out.println("Coste Total: " + calcularCosteTotal() + "€ | Progreso: " + calcularProgreso() + "%");
        System.out.println("==================================\n");
    }
}