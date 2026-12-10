package proyectounidad3.model;

public class Tarea {
    private String codigo;
    private String descripcion;
    private int horasEstimadas;
    private int horasReales;
    private EstadoTarea estado;
    private Empleado empleadoAsignado;

    public Tarea(String codigo, String descripcion, int horasEstimadas, EstadoTarea estado) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = estado;
    }

    public void imputarHoras(int horas) {
        if (horas > 0) {
            this.horasReales += horas;
            if (this.estado == EstadoTarea.PENDIENTE) {
                this.estado = EstadoTarea.EN_PROCESO;
            }
        }
    }

    public void asignarEmpleado(Empleado emp) {
        this.empleadoAsignado = emp;
    }

    public double calcularCosteTarea() {
        if (empleadoAsignado == null) {
            return 0.0;
        }
        // Polimorfismo: si es Senior aplica tarifaHora + plusEspecialidad
        return empleadoAsignado.calcularCosteJornada(horasReales);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getHorasEstimadas() {
        return horasEstimadas;
    }

    public int getHorasReales() {
        return horasReales;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
    }

    public Empleado getEmpleadoAsignado() {
        return empleadoAsignado;
    }
}
