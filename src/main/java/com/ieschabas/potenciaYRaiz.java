package com.ieschabas;

/**
 * La clase potenciaYRaiz te saca la raiz cuadrada y su potencia dado el atributo
 * numero
 */
public class potenciaYRaiz {
    private int numero;

    /**
     * Constructor por defecto
     */
    public potenciaYRaiz(){}

    /**
     * Constructor sobrecargado
     * @param numero
     */
    public potenciaYRaiz(int numero){
        this.numero = numero;
    }

    /**
     * Inserta el numero del objeto potenciaYRaiz
     * @param numero
     */
    public void SetNumero(int numero){
        this.numero = numero;
    }

    /**
     * Devuelve el numero del objeto potenciaYRaiz
     * @return
     */
    public int getNumero(){
        return this.numero;
    }

    /**
     * metodo que hace la raiz cuadrada del numero
     * @return resultadoRaiz
     */

    //Método Raiz
    public double setRaiz(){
        return Math.sqrt(this.numero);
    }

    /**
     * Metodo que dada una potnecia de el resultado del numero a la pontecia dada
     * @param potencia
     * @return resultadoPotencia
     */
    //Método potencia
    public double setPotencia(int potencia){
        return Math.pow(this.numero, potencia);
    }
}
