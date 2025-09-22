package com.ieschabas;

/**
 * Clase que define un rectangulo
 * @author jesmardel
 * @version 1.0
 */

public class rectangulo {
    private double base;
    private double altura;

    /**
     * Constructor por defecto de la clase rectangulo
     */

    public rectangulo(){}

    /**
     * Conructor sobrecargado de la clase rectangulo
     * @param base
     * @param altura
     */
    public rectangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    //Setters

    /**
     * Metodo que establece la base del rectangulo
     * @param base
     */
    public void setBase(double base){
        this.base = base;
    }

    /**
     * Metodo que establece la altura del rectangulo
     * @param altura
     */
    public void setAltura(double altura){
        this.altura = altura;
    }

    //Getters

    /**
     * Metodo que devuelve la base de la clase rectangulo
     * @return base
     */

    public double getBase(){
        return this.base;
    }

    /**
     * Metodo que devuelve la altura de la clase rectangulo
     * @return altura
     */
    public double getAltura(){
        return this.altura;
    }

    /**
     * Metodo que calcula el area de la clase rectangulo
     * @return area
     */
    public double calculoArea(){
        return this.altura*this.base;
    }



}
