package com.ieschabas;

/**
 * La clase cuentaBancaria te permite retirar y insertar dinero dados los atributos
 * saldo y titular
 * @author jesmardel
 * @version 1.0
 */
public class cuentaBancaria {
    private double saldo;
    private String titular;

    // Constructor por defecto
    /**
     * Constructor por defecto crea una instancia de persona sin datos
     */
    public cuentaBancaria() {}

    // Constructor correcto

    /**
     * Constructor sobrecargado
     * @param titular
     * @param saldoInicial
     */
    public cuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Setters

    /**
     * Inserta el titular del objeto cuentaBancaria
     * @param titular
     */
    public void setTitular(String titular) {
        this.titular = titular;
    }

    /**
     * Inserta el saldo del objeto cuentaBancaria
     * @param saldo
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Metodo que ingresa dinero dado el atributo ingreso
     * @param ingresado
     */
    // Ingresar dinero
    public void ingresar(double ingresado){
        if (ingresado > 0) {
            this.saldo += ingresado;
            System.out.println("Se ha ingresado " + ingresado + "€. A tu cuenta. Actualmente tienes " + saldo + "€");
        } else {
            System.out.println("La cantidad a ingresar debe ser positiva.");
        }
    }

    /**
     * Metodo que retira dinero dado el atributo retirado
     * @param retirado
     */
    // Retirar dinero
    public void retirar(double retirado){
        if (retirado > 0) {
            if (retirado <= this.saldo) {
                this.saldo -= retirado;
                System.out.println("Se ha retirado " + retirado + "€. Actualmente tienes un saldo de " + saldo + "€");
            } else {
                System.out.println("Saldo insuficiente para retirar esa cantidad.");
            }
        } else {
            System.out.println("La cantidad a retirar debe ser positiva.");
        }
    }

    // Mostrar saldo

    /**
     * Metodo que te muestra tu saldo actual en una frase
     */
    public void mostrarSaldo(){
        System.out.println("Titular: " + this.titular + " Saldo: " + this.saldo + "€");
    }

    /**
     * Devuelve el saldo del objeto cunetaBancaria
     * @return saldo
     */
    // Getters
    public double getSaldo(){
        return this.saldo;
    }

    /**
     * Devuelve el titular del objeto cuentaBancaria
     * @return titular
     */

    public String getTitular(){
        return this.titular;
    }
}
