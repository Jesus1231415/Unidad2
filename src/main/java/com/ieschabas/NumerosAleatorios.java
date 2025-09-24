package com.ieschabas;
import java.util.Random;
/**
 * La clase Random te da 10 numeros al azar
 * @author jesmardel
 * @version 1.0
 */


public class NumerosAleatorios {
    public static void main(String[] args) {
        Random random = new Random();

        System.out.println("10 números aleatorios:");

        for (int i = 0; i < 10;i++) {
            int numero = random.nextInt(10000); // genera un número entre 0 y 99
            System.out.println("Número " + (i + 1) + ": " + numero);
        }
    }
}
