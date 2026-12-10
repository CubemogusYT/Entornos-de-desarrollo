package proyectounidad3.model;

import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora,
                               boolean disponible, double plusEspecialidad) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusEspecialidad);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    public void registrarProyecto(ProyectoSoftware proyecto) {
        if (!listaProyectos.contains(proyecto)) {
            listaProyectos.add(proyecto);
        }
    }

    @Override
    public void mostrarFicha() {
        System.out.printf("[%s] %s (Dev Senior) - %.2f EUR/h (+%.2f EUR/h) | Proyectos: %d%n",
                idEmpleado, nombre, tarifaHora, plusEspecialidad, listaProyectos.size());
    }

    public double getPlusEspecialidad() {
        return plusEspecialidad;
    }

    public void setPlusEspecialidad(double plusEspecialidad) {
        this.plusEspecialidad = plusEspecialidad;
    }

    public ArrayList<ProyectoSoftware> getListaProyectos() {
        return listaProyectos;
    }
}
