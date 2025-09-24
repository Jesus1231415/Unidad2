package com.ieschabas;

/**
 * La clase Calculadora hace las operaciones sumar,restar,multiplicar y dividir dado los atributos
 * num1 y num2
 * @author jesmardel
 * @version 1.0
 */
public class Calculadora {
    private double num1;
    private double num2;

    // Constructor vacío

    /**
     * Constructor por defecto
     */
    public Calculadora() {
    }

    // Constructor con parámetros

    /**
     * Constructor sobrecargado
     * @param num1
     * @param num2
     */
    public Calculadora(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    // Getters

    /**
     * Devuelve el numero1 del objeto Calculadora
     * @return num1
     */
    public double getNum1() {
        return num1;
    }

    /**
     * Devuelve el numero2 del objeto Calculadora
     * @return
     */

    public double getNum2() {
        return num2;
    }

    // Setters

    /**
     * Inserta el  numero1 del objeto Calculadora
     * @param num1
     */
    public void setNum1(double num1) {
        this.num1 = num1;
    }

    /**
     * Inserta el numero2 del objeto Calculadora
     * @param num2
     */

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    // Métodos para operaciones usando num1 y num2

    /**
     * Metodo que suma los dos atributos
     * @return suma
     */
    public double suma() {
        System.out.println("La suma es: "+(this.num1+this.num2));
        return 0;
    }

    /**
     * Metodo que resta los dos atributos
     * @return resta
     */
    public double resta() {
        System.out.println("La resta es: "+(this.num1-this.num2));
        return 0;
    }

    /**
     * Metodo que multiplica los dos atributos
     * @return multiplicacion
     */
    public double multiplicacion() {
        System.out.println("La multiplicación es: "+(this.num1*this.num2));
        return 0;
    }

    /**
     * Metodo que divide los dos atributos y si el segundo atributo es 0 da una advertencia*
     * @return division
     */
    public double division() {
        if (num2 == 0) {
            System.out.println("No se puede dividir entre cero");
        }
        else {
            System.out.println("La división es: "+(this.num1/this.num2));
            return 0;
        }
        return 0;
    }
}