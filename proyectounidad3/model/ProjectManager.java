package proyectounidad3.model;

import java.util.ArrayList;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;

    public ProjectManager(String idEmpleado, String nombre, double tarifaHora,
                          boolean disponible, double plusGestion) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusGestion = plusGestion;
        this.listaProyectosLiderados = new ArrayList<>();
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    public void registrarProyectoLiderado(ProyectoSoftware proyecto) {
        if (!listaProyectosLiderados.contains(proyecto)) {
            listaProyectosLiderados.add(proyecto);
        }
    }

    public boolean aprobarPresupuesto(double presupuesto) {
        return presupuesto > 0;
    }

    public String evaluarRiesgoProyecto(ProyectoSoftware proyecto) {
        double coste = proyecto.calcularCosteTotal();
        if (coste > proyecto.getPresupuestoMaximo()) {
            return "ALTO (presupuesto superado)";
        }
        if (coste >= proyecto.getPresupuestoMaximo() * 0.8) {
            return "MEDIO (cerca del limite)";
        }
        return "BAJO";
    }

    @Override
    public void mostrarFicha() {
        System.out.printf("[%s] %s (Project Manager) - %.2f EUR/h | Plus gestion: +%.2f EUR | Proyectos: %d%n",
                idEmpleado, nombre, tarifaHora, plusGestion, listaProyectosLiderados.size());
    }

    public double getPlusGestion() {
        return plusGestion;
    }

    public void setPlusGestion(double plusGestion) {
        this.plusGestion = plusGestion;
    }

    public ArrayList<ProyectoSoftware> getListaProyectosLiderados() {
        return listaProyectosLiderados;
    }
}
