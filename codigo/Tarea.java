package entorno.ProyectoPOO.codigo;

public class Tarea {
    private String codigo;
    private String descripcion;
    private int horasEstimadas;
    private int horasReales;
    private String estado;
    private Empleado empleadoAsignado;

    public Tarea(String codigo, String descripcion, int horasEstimadas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = "Pendiente";
        this.empleadoAsignado = null;
    }

    public void imputarHoras(int horas) {
        this.horasReales += horas;

        if (this.estado.equals("Pendiente")) {
            this.estado = "En proceso";
        }
        if (this.horasReales >= this.horasEstimadas) {
            this.estado = "Finalizada";
        }
    }

    public void asignarEmpleado(Empleado emp) {
        this.empleadoAsignado = emp;
    }

    public String getEstado() {
        return estado;
    }

    public double calcularCosteTarea() {
        if (empleadoAsignado == null)
            return 0.0;
        return empleadoAsignado.calcularCosteJornada(horasReales);
    }

    public String toString() {
        return "  [" + codigo + "] " + descripcion + " | Horas: " + horasReales + "/" + horasEstimadas + " | Estado: "
                + estado;
    }
}