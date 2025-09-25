package com.ieschabas;

/**
 * La clase Circulo calcula el area de un circulo dado los atributos
 * radio
 * @author jesmardel
 * @version 1.0
 */
public class Circulo {
    private double radio;
    private String color;

    /**
     * Constructor por defecto
     */
    public Circulo() {}

    /**
     * Constructor sobrecargado
     * @param radio
     * @param color
     */
    public Circulo(double radio,String color) {
        this.radio = radio;
        this.color = color;
    }

    /**
     * Insertar el radio del objeto Circulo
     * @param radio
     */

    public void  setRadio(double radio) {
        this.radio = radio;
    }

    /**
     * Insertar el color del objeto Circulo
     * @param color
     */
    public void  setColor(String color) {
        this.color = color;
    }

    /**
     * Devuelve el color del objeto Circulo
     * @return color
     */

    public String getColor() {
        return this.color;
    }

    /**
     * Devuelve el radio del objeto Circulo
     * @return radio
     */
    public double getRadio() {
        return this.radio;
    }

    /**
     * metodo para sacar el area del Circulo
     *
     * @return
     */
    public double calcularArea(){
        System.out.println("El area del ciruclo de color "+this.color+" es: "+(this.radio*this.radio));
        return 0;
    }
}

//hola