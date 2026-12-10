package proyectounidad3.model;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora,
                               boolean disponible, DesarrolladorSenior tutorAsignado) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return proyectosActuales == 0 && proyectoAsignado == null;
    }

    @Override
    public void mostrarFicha() {
        String tutor = (tutorAsignado != null) ? tutorAsignado.getNombre() : "Sin tutor";
        String proyecto = (proyectoAsignado != null) ? proyectoAsignado.getNombreProyecto() : "Ninguno";
        System.out.printf("[%s] %s (Dev Junior) - %.2f EUR/h | Tutor: %s | Proyecto: %s%n",
                idEmpleado, nombre, tarifaHora, tutor, proyecto);
    }

    public DesarrolladorSenior getTutorAsignado() {
        return tutorAsignado;
    }

    public void setTutorAsignado(DesarrolladorSenior tutorAsignado) {
        this.tutorAsignado = tutorAsignado;
    }

    public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }

    public void setProyectoAsignado(ProyectoSoftware proyectoAsignado) {
        this.proyectoAsignado = proyectoAsignado;
    }
}