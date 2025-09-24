package com.ieschabas;

/**
 * Metodo que te saca la información de un libro dado los atributos
 * titulo,paginas y autor
 * @author jesmardel
 * @version 1.0
 */

public class Libro {
    private String titulo;
    private String autor;
    private int paginas;

    /**
     * Constructor por defecto crea una instancia de persona sin datos
     */
    public Libro(){}

    /**
     * Constructor sobrecargado
     * @param titulo
     * @param autor
     * @param paginas
     */
    public Libro(String titulo, String autor, int paginas){
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    /**
     * Inserta el titulo del objeto Libro
     * @param titulo
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Inserta el autor del objeto Libro
     * @param autor
     */
    public void setAutor(String autor) {
        this.autor = autor;
    }

    /**
     * Inserta las paginas del objeto Libro
     * @param paginas
     */
    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    /**
     * Devuelve el titulo del objeto Libro
     * @return titulo
     */
    public String getTitulo() {
        return this.titulo;
    }

    /**
     * Devuelve el autor del objeto Libro
     * @return autor
     */
    public String getAutor() {
        return this.autor;
    }

    /**
     * devuelve las paginas del objeto Libro
     * @return paginas
     */
    public int getPaginas() {
        return this.paginas;
    }
     //Método mostrar información

    /**
     * Metodo que dados los atriutos te saca la infromación del libro
     */
    public void mostrarInformacion(){
        System.out.println("El libro con el titulo: " + this.titulo + "\nEs del autor " + this.autor + " y tiene " + this.paginas + " paginas");
    }

}


