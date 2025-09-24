package com.ieschabas;

/**
 * La clase alumno define si un alumno esta aprobado o suspendido dandole los parametros
 * nombre del alumno y nota del alumno
 * @author jesmardel
 * @version 1.0
 */
public class Alumno {
    private String nombre;
    private double nota;

    /**
     * Constructor por defecto crea una instancia de persona sin datos
     */
    Alumno(){}

    /**
     * Constructor sobrecargado
     * @param nombre
     * @param nota
     */
    Alumno(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    /**
     * inserta el nombre en el objeto Alumno
     * @param nombre
     */
    public void setNombre(String nombre) {

        this.nombre = nombre;
    }

    /**
     * inserta la nota en el objeto Alumno
     * @param nota
     */
    public void setNota(double nota) {

        this.nota = nota;
    }

    /**
     * Devuelve el nombre del objeto persona
     * @return nombre
     */
    public String getNombre() {
        return this.nombre;
    }

    /**
     * devuelve la nota del objeto Alumno
     * @return nota
     */
    public double getNota() {
        return this.nota;
    }

    /**
     * El metodo que comprueba si una nota esta aprobada o suspendida
     */
    public void aprobado(){
        if (this.nota>=5.0){
            System.out.println("El alumno "+ this.nombre +" esta aprobado");
        }
        else {
            System.out.println("El alumno "+ this.nombre +" no esta aprobado");
        }
    }
}
