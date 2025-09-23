package com.ieschabas;

public class potenciaYRaiz {
    private int numero;

    public potenciaYRaiz(){}

    public potenciaYRaiz(int numero){
        this.numero = numero;
    }
    public void SetNumero(int numero){
        this.numero = numero;
    }
    public int getNumero(){
        return this.numero;
    }

    //Método Raiz
    public double setRaiz(){
        return Math.sqrt(this.numero);
    }

    //Método potencia
    public double setPotencia(int potencia){
        return Math.pow(this.numero, potencia);
    }
}
