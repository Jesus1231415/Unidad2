package com.ieschabas;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Instanciamos un objeto persona
        Persona persona1 = new Persona();
        //Hemos añadido datos al objeto persona
        persona1.setNombre("Francisco");
        persona1.setApellido("Colmenero Ruiz");
        persona1.setDni(String.valueOf(13212511));
        persona1.setedad(18);
        persona1.setTelefono("+346567890");

        //Imprimimos los datos por consola
        System.out.println(persona1.toString());

        //Instanciamos otro objeto persona con constructor sobrecargado
        Persona persona2 = new Persona(25, "4124414", "Luis", "Francisco Perez","+346785634" );
        System.out.println(persona2.toString());

        //Cambiamos la edad a 50 y imprimir el objeto
        persona1.setedad(50);
        //Comprobamos que se ha establecido la edad
        System.out.println("Nueva edad: " + persona1.getEdad());
        //Imprimimos todo el objeto
        System.out.println(persona1.toString());


        //Uso de la clase rectangulo
        rectangulo rectangulo1 = new rectangulo();

        rectangulo rectangulo2 = new rectangulo(2.4,2.6);

        //Setear la base y la altura del retangulo

        rectangulo1.setBase(2.5);
        rectangulo1.setAltura(2.5);

        System.out.println("El area del rectangulo1: "+ rectangulo1.calculoArea());

        System.out.println("El area del rectangulo2 : "+  rectangulo2.calculoArea());



        //Uso de la clase cuentaBancaria

        cuentaBancaria cuenta1= new cuentaBancaria();
        cuentaBancaria cuenta2= new cuentaBancaria("Luis",10000);

        //Setear el saldo y el titular

        cuenta1.setTitular("Francisco");
        cuenta1.setSaldo(5000);
        cuenta1.ingresar(123);
        cuenta2.retirar(123);

        System.out.println("la cuenta bancaria del titutlar: "+cuenta1.getTitular()+" Tiene un saldo de: " + cuenta1.getSaldo()+"€");
        System.out.println("la cuenta bancaria del titutlar: "+cuenta2.getTitular()+" Tiene un saldo de: " + cuenta2.getSaldo()+"€");


        //Uso clase potenciaYRaiz

        potenciaYRaiz raizypotencia1  = new potenciaYRaiz(10);
        potenciaYRaiz raizypotencia2  = new potenciaYRaiz();

        double resultadoRaiz1 = raizypotencia1.setRaiz();
        raizypotencia2.setRaiz();

        double resultadoRaiz2 = raizypotencia2.setRaiz();

        System.out.println("El resultado de la raiz cuadrada es: "+ resultadoRaiz1);
        System.out.println("El resultado de la raiz cuadrada es: "+ resultadoRaiz2);


        //Uso de la clase libro
        Libro libro1 = new Libro();
        Libro libro2 = new Libro("El castillo infinito","Luis",215);

        libro1.setTitulo("El principito");
        libro1.setAutor("Gloria");
        libro1.setPaginas(125);

        System.out.println();
        libro1.mostrarInformacion();

        System.out.println();
        libro2.mostrarInformacion();

        //uso de la clase alumno
        Alumno  alumno1 = new Alumno("jose",4.9);
        Alumno alumno2 = new Alumno();
        alumno2.setNombre("fran");
        alumno2.setNota(5.6);

        alumno2.aprobado();
        alumno1.aprobado();


        //Uso clase circulo
        Circulo circulo1 = new Circulo(5.12,"Rojo");
        Circulo circulo2 = new Circulo();
        circulo2.setRadio(12.45);
        circulo2.setColor("Rosita");
        System.out.println();
        circulo1.calcularArea();
        System.out.println();
        circulo2.calcularArea();

        //Uso de la clase calculadora
        Calculadora calc = new Calculadora(2.0, 10.0);
        Calculadora calc2 = new Calculadora();
        calc2.setNum1(10.5);
        calc2.setNum2(0.0);
        System.out.println("\nCalculadora");
        calc2.division();
    }
}
