package com.ieschabas;

public class cuentaBancaria {
    private double saldo;
    private String titular;

    // Constructor por defecto
    public cuentaBancaria() {}

    // Constructor correcto
    public cuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Setters
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Ingresar dinero
    public void ingresar(double ingresado){
        if (ingresado > 0) {
            this.saldo += ingresado;
            System.out.println("Se ha ingresado " + ingresado + "€. A tu cuenta. Actualmente tienes " + saldo + "€");
        } else {
            System.out.println("La cantidad a ingresar debe ser positiva.");
        }
    }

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
    public void mostrarSaldo(){
        System.out.println("Titular: " + this.titular + " Saldo: " + this.saldo + "€");
    }

    // Getters
    public double getSaldo(){
        return this.saldo;
    }

    public String getTitular(){
        return this.titular;
    }
}
