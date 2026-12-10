package entorno.ProyectoPOO.codigo;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- DevStudio S.L. ---\n");

        ProjectManager pm = new ProjectManager("EMP-01", "Ana", 50.0, true, 20.0);
        DesarrolladorSenior senior = new DesarrolladorSenior("EMP-02", "Luis", 40.0, true, 15.0);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("EMP-03", "Carlos", 20.0, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("EMP-04", "Marta", 22.0, true, senior);

        ProyectoSoftware proyecto1 = new ProyectoSoftware("Proyecto Alfa", "Cliente A", 50000.0);
        ProyectoSoftware proyecto2 = new ProyectoSoftware("Proyecto Beta", "Cliente B", 75000.0);

        proyecto1.agregarEmpleado(pm);
        proyecto1.agregarEmpleado(senior);
        proyecto2.agregarEmpleado(pm);
        proyecto2.agregarEmpleado(senior);

        proyecto1.agregarEmpleado(junior1);

        proyecto2.agregarEmpleado(junior2);

        Tarea t1 = new Tarea("T-101", "Diseño BD", 40);
        t1.asignarEmpleado(senior);
        t1.imputarHoras(35);

        Tarea t2 = new Tarea("T-102", "UI", 30);
        t2.asignarEmpleado(junior1);
        t2.imputarHoras(30);

        Tarea t3 = new Tarea("T-201", "Plan", 20);
        t3.asignarEmpleado(pm);
        t3.imputarHoras(10);

        proyecto1.agregarTarea(t1);
        proyecto1.agregarTarea(t2);
        proyecto2.agregarTarea(t3);

        proyecto1.generarInforme();
        proyecto2.generarInforme();

        pm.aprobarPresupuesto();
        pm.evaluarRiesgoProyecto();
    }
}