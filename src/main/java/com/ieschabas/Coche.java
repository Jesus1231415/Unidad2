package com.ieschabas;

/**
 * La clase Coche dada la velocidad como atributo puedes hacer que frene o acelere
 */
public class Coche {
    // Atributos
    private int velocidad;
    private String color;

    //Constructor por defecto
    /**
     * Constructor por defecto crea una instancia de persona sin datos
     */
    public Coche() {}

    // Constructor

    /**
     * Constructor sobrecargado
     * @param color
     * @param velocidad
     */
    public Coche(String color) {
        this.velocidad = velocidad; // velocidad inicial
        this.color = color;
    }

    /**
     * metodo que dado el incremento hace que acelere el objeto Coche
     * @param incremento
     */
    // Método para acelerar (incrementar velocidad)
    public void acelerar(int incremento) {
        if (incremento > 0) {
            velocidad += incremento;
            System.out.println("El coche de color "+this.color+" esta acelerando. " + velocidad + " km/h");
        } else {
            System.out.println("El incremento debe ser positivo.");
        }
    }

    /**
     * metodo que dado el decremento hace que frene el objeto Coche
     * @param decremento
     */
    // Método para frenar (disminuir velocidad)
    public void frenar(int decremento) {
        if (decremento > 0) {
            velocidad -= decremento;
            if (velocidad < 0) {
                velocidad = 0;
            }
            System.out.println("El coche de color "+this.color+" esta frenando. " + velocidad + " km/h");
        } else {
            System.out.println("El decremento debe ser positivo.");
        }
    }

    // Setters

    /**
     * Inserta el color del objeto Coche
     * @param color
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * Inserta la velocidad del objeto Coche
     * @param velocidad
     */
    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    // Getters

    /**
     * Devuelve la velocidad del objeto Coche
     * @return velocidad
     */
    public int getVelocidad() {
        return velocidad;
    }

    /**
     * Devuelve el color del objeto Coche
     * @return color
     */
    public String getColor() {
        return color;
    }
}
