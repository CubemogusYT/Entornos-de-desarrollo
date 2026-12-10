package proyectounidad3.app;

import proyectounidad3.model.*;

public class Main {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager("PM-01", "Laura Mendez", 60.0, true, 300.0);
        DesarrolladorSenior senior = new DesarrolladorSenior("SR-01", "Carlos Ruiz", 40.0, true, 8.0);
        DesarrolladorJunior junior1 = new DesarrolladorJunior("JR-01", "Ana Gomez", 22.0, true, senior);
        DesarrolladorJunior junior2 = new DesarrolladorJunior("JR-02", "David Perez", 20.0, true, senior);

        ProyectoSoftware alfa = new ProyectoSoftware("Proyecto Alfa", "Logistica Global S.A.", 4500.0, pm);
        ProyectoSoftware beta = new ProyectoSoftware("Proyecto Beta", "Finanzas Norte S.L.", 3200.0, pm);

        // Asignacion multiple de PM y Senior
        alfa.agregarEmpleado(pm);
        alfa.agregarEmpleado(senior);
        beta.agregarEmpleado(pm);
        beta.agregarEmpleado(senior);

        // Asignacion valida de junior1 a Alfa y junior2 a Beta
        alfa.agregarEmpleado(junior1);
        beta.agregarEmpleado(junior2);

        // Intento de infraccion: junior1 ya esta en Alfa
        beta.agregarEmpleado(junior1);

        // Tareas e imputacion de horas
        Tarea t1 = new Tarea("T-101", "Modelo de Datos", 10, EstadoTarea.PENDIENTE);
        t1.asignarEmpleado(senior);
        t1.imputarHoras(10);
        t1.setEstado(EstadoTarea.FINALIZADA);

        Tarea t2 = new Tarea("T-102", "API Rest Auth", 15, EstadoTarea.PENDIENTE);
        t2.asignarEmpleado(junior1);
        t2.imputarHoras(15);

        Tarea t3 = new Tarea("T-103", "Panel de Facturacion", 12, EstadoTarea.PENDIENTE);
        t3.asignarEmpleado(junior2);
        t3.imputarHoras(8);

        alfa.agregarTarea(t1);
        alfa.agregarTarea(t2);
        beta.agregarTarea(t3);

        alfa.generarInforme();
        beta.generarInforme();
    }
}
