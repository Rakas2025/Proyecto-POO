package entorno.ProyectoPOO.codigo;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora, boolean disponible,
            DesarrolladorSenior tutor) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutor;
    }

    public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }

    public void setProyectoAsignado(ProyectoSoftware p) {
        this.proyectoAsignado = p;
    }

    public double calcularCosteJornada(int horas) {
        return horas * tarifaHora;
    }

    public void mostrarFicha() {
        System.out.println("  [JUNIOR] " + nombre + " | Tutor: "
                + (tutorAsignado != null ? tutorAsignado.getNombre() : "Ninguno"));
    }

    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return proyectosActuales < 1;
    }
}