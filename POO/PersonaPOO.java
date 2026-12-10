package POO;
public class PersonaPOO {
    private String nombre;
    private int edad;

    public PersonaPOO(String nombreNuevo, int edadNueva) {
        this.nombre =  nombreNuevo;
        this.edad = edadNueva;
    }
    public void mostrarInformación(){
        System.out.println("La persona " + this.nombre + " tiene " + this.edad + " años.");
    }
    public static void main (String[] args){
        PersonaPOO persona1 = new PersonaPOO("Daniel", 18);
        PersonaPOO persona2 = new PersonaPOO("Sebástian", 20);

        persona1.mostrarInformación();
        persona2.mostrarInformación();
    }
}
