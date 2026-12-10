package proyectounidad3.model;

import java.util.ArrayList;

public class ProyectoSoftware {
    private String nombreProyecto;
    private String cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private ArrayList<Empleado> equipoTrabajo;
    private ArrayList<Tarea> listaTareas;

    public ProyectoSoftware(String nombreProyecto, String cliente, double presupuestoMaximo,
                            ProjectManager managerResponsable) {
        this.nombreProyecto = nombreProyecto;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuestoMaximo;
        this.managerResponsable = managerResponsable;
        this.equipoTrabajo = new ArrayList<>();
        this.listaTareas = new ArrayList<>();

        if (managerResponsable != null) {
            managerResponsable.registrarProyectoLiderado(this);
        }
    }

    public boolean agregarEmpleado(Empleado emp) {
        if (emp == null || equipoTrabajo.contains(emp)) {
            return false;
        }

        if (emp instanceof DesarrolladorJunior junior) {
            int actuales = (junior.getProyectoAsignado() == null) ? 0 : 1;
            if (!junior.puedeAsignarseAProyecto(actuales)) {
                System.out.printf("[ALERTA SISTEMA]: El DesarrolladorJunior '%s' ya esta asignado/a a '%s' y NO puede sumarse a '%s'.%n",
                        junior.getNombre(),
                        junior.getProyectoAsignado().getNombreProyecto(),
                        this.nombreProyecto);
                return false;
            }
            equipoTrabajo.add(junior);
            junior.setProyectoAsignado(this);
            return true;
        }

        if (emp instanceof DesarrolladorSenior senior) {
            if (!senior.puedeAsignarseAProyecto(senior.getListaProyectos().size())) {
                return false;
            }
            equipoTrabajo.add(senior);
            senior.registrarProyecto(this);
            return true;
        }

        if (emp instanceof ProjectManager pm) {
            if (!pm.puedeAsignarseAProyecto(pm.getListaProyectosLiderados().size())) {
                return false;
            }
            equipoTrabajo.add(pm);
            pm.registrarProyectoLiderado(this);
            return true;
        }

        return false;
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea != null) {
            listaTareas.add(tarea);
        }
    }

    public double calcularCosteTotal() {
        double total = 0.0;
        for (Tarea t : listaTareas) {
            total += t.calcularCosteTarea();
        }
        return total;
    }

    public double calcularProgreso() {
        if (listaTareas.isEmpty()) {
            return 0.0;
        }
        int finalizadas = 0;
        for (Tarea t : listaTareas) {
            if (t.getEstado() == EstadoTarea.FINALIZADA) {
                finalizadas++;
            }
        }
        return (finalizadas * 100.0) / listaTareas.size();
    }

    public void generarInforme() {
        double coste = calcularCosteTotal();
        double margen = presupuestoMaximo - coste;

        System.out.println("============================================================");
        System.out.println("PANEL DE CONTROL DE PROYECTO - DEVSTUDIO S.L.");
        System.out.println("============================================================");
        System.out.println("PROYECTO:    " + nombreProyecto);
        System.out.printf("MANAGER:     %s (PM) | Plus Gestion: +%.2f EUR%n",
                managerResponsable.getNombre(), managerResponsable.getPlusGestion());
        System.out.println("CLIENTE:     " + cliente);
        System.out.printf("ESTADO:      %.0f%% Completado | Riesgo: %s%n",
                calcularProgreso(), managerResponsable.evaluarRiesgoProyecto(this));

        System.out.println("\nEQUIPO ASIGNADO:");
        for (Empleado emp : equipoTrabajo) {
            System.out.print("  * ");
            emp.mostrarFicha();
        }

        System.out.println("\nLISTADO DE TAREAS:");
        for (Tarea t : listaTareas) {
            String responsable = (t.getEmpleadoAsignado() != null)
                    ? t.getEmpleadoAsignado().getNombre()
                    : "Sin asignar";
            System.out.printf("  - %s | %s (Asignado: %s) | %dh | %s | %.2f EUR%n",
                    t.getCodigo(), t.getDescripcion(), responsable,
                    t.getHorasReales(), t.getEstado(), t.calcularCosteTarea());
        }

        System.out.println("\nRESUMEN FINANCIERO:");
        System.out.printf("  * Coste Acumulado:  %.2f EUR%n", coste);
        System.out.printf("  * Presupuesto Max:  %.2f EUR (Margen restante: %.2f EUR)%n%n",
                presupuestoMaximo, margen);
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public String getCliente() {
        return cliente;
    }

    public double getPresupuestoMaximo() {
        return presupuestoMaximo;
    }

    public ProjectManager getManagerResponsable() {
        return managerResponsable;
    }
}
