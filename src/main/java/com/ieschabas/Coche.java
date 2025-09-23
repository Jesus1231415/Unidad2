package com.ieschabas;

public class Coche {
    // Atributos
    private int velocidad;
    private String color;

    //Constructor por defecto
    public Coche() {}

    // Constructor
    public Coche(String color) {
        this.velocidad = 0; // velocidad inicial
        this.color = color;
    }

    // Método para acelerar (incrementar velocidad)
    public void acelerar(int incremento) {
        if (incremento > 0) {
            velocidad += incremento;
            System.out.println("Acelerando. Velocidad actual: " + velocidad + " km/h");
        } else {
            System.out.println("El incremento debe ser positivo.");
        }
    }

    // Método para frenar (disminuir velocidad)
    public void frenar(int decremento) {
        if (decremento > 0) {
            velocidad -= decremento;
            if (velocidad < 0) {
                velocidad = 0;
            }
            System.out.println("Frenando. Velocidad actual: " + velocidad + " km/h");
        } else {
            System.out.println("El decremento debe ser positivo.");
        }
    }

    // Setters
    public void setColor(String color) {
        this.color = color;
    }
    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    // Getters
    public int getVelocidad() {
        return velocidad;
    }
    public String getColor() {
        return color;
    }
}
