package com.ieschabas;

/**
 * La clase persona deine un objeto de tipo persona con atributos como
 * nombre, apellido, dni, telefono, y edad
 * @author jesmardel
 * @version 1.0
 */
public class Persona {
    private int edad;
    private String dni;
    private String nombre;
    private String apellido;
    private String telefono;

    //Construtores

    /**
     * Constructor por defecto crea una instancia de persona sin datos
     */
    /*
    public Persona() {
        this.edad = 17;
        this.dni = "123456789N";
        this.nombre = "Jesús";
        this.apellido = "marti de la rosa";
        this.telefono = "+34 678 94 42 41";
    }*/
    public Persona() {
    }

    /**
     * Constructo sobrecargado de la clase persona, crea una instruccion los
     * datos
     * @param edad
     * @param dni
     * @param nombre
     * @param apellido
     * @param telefono
     */
    public Persona(int edad, String dni, String nombre, String apellido, String telefono) {
        this.edad = edad;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;

    }

    //Setters

    /**
     * Inserta la edad en el objeto persona
     * @param edad
     */
    public void setedad (int edad) {
        this.edad = edad;
    }

    /**
     * Inserta el dni en el objeto persona
     * @param dni
     */
    public void setDni (String dni) {
        this.dni = dni;
    }

    /**
     * Inserta el nombre en el objeto persona
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Inserta el apellido en el objeto persona
     * @param apellido
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Inserta el telefono en el objeto persona
     * @param telefono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }


    //Setters

    /**
     * Devuelve la edad del objeto persona
     * @return edad
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Devuelve en dni del objeto persona
     * @return dni
     */
    public String getDni() {
        return dni;
    }

    /**
     * Devuelve el nombre del objeto persona
     * @return nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve el apellido del objeto persona
     * @return apellido
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * devuelve el telefono del objeto persona
     * @return telefono
     */
    public String getTelefono() {
        return telefono;
    }

    //Metodo que imprime el objeto

    /**
     * Devuelve el objeto persona en formato cadena
     * @return cadena con los valores del objeto persona
     */
    public String toString(){
        return "Nombre " + this.nombre + "\nApellido " + this.apellido + "\nEdad " + this.edad + "\ndni " + this.dni + "\ntelefono " + this.telefono;
    }

}
