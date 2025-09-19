package com.ieschabas;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Instanciamos un objeto persona
        Persona persona1 = new Persona();
        //Hemos añadido datos al objeto persona
        persona1.setNombre("Francisco");
        persona1.setApellido("Colmenero Ruiz");
        persona1.setDni(String.valueOf(13212511));
        persona1.setedad(18);
        persona1.setTelefono("+346567890");

        //Imprimimos los datos por consola
        System.out.println(persona1.toString());

        //Instanciamos otro objeto persona con constructor sobrecargado
        Persona persona2 = new Persona(25, "4124414", "Luis", "Francisco Perez","+346785634" );
        System.out.println(persona2.toString());

        //Cambiamos la edad a 50 y imprimir el objeto
        persona1.setedad(50);
        //Comprobamos que se ha establecido la edad
        System.out.println("Nueva edad: " + persona1.getEdad());
        //Imprimimos todo el objeto
        System.out.println(persona1.toString());

    }
}
//hola