package com.ieschabas;

public class Libro {
    private String titulo;
    private String autor;
    private int paginas;

    public Libro(){}

    public Libro(String titulo, String autor, int paginas){
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public String getTitulo() {
        return this.titulo;
    }
    public String getAutor() {
        return this.autor;
    }
    public int getPaginas() {
        return this.paginas;
    }
     //Método mostrar información

    public void mostrarInformacion(){
        System.out.println("El libro con el titulo: " + this.titulo + "\nEs del autor " + this.autor + " y tiene " + this.paginas + " paginas");
    }

}


