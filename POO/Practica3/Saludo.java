package POO.Practica3;
//Paso 1 - Identificar la clase a diseñar:
public class Saludo{

    //Paso 2 - Identificar los atributoss de la claseen cuestión:
    private String Información;

    //Paso 3 - Implementar las funciones de la clase:
    //Paso 3.1 - Crear constructores:
    public Saludo (String newInfo){
        this.Información = newInfo;
    }

//Paso 3.2 - Crear funciones:
    public void mostrar (){º
        System.out.println(this.Información);
    }
}