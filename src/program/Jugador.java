/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package program;

/**
 *
 * @author aula12
 */
public class Jugador {
    
    private String nombre;
    private int edad;
    private double altura; // en metros
    private double peso;   // en kilogramos
    private String posicion;
    private int numero;
    private String equipo;

 
    public Jugador(String nombre, int edad, double altura, double peso, String posicion, int numero, String equipo) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
        this.peso = peso;
        this.posicion = posicion;
        this.numero = numero;
        this.equipo = equipo;
    }

    
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public String getPosicion() {
        return posicion;
    }

    public int getNumero() {
        return numero;
    }

    public String getEquipo() {
        return equipo;
    }

    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    
    public void mostrarInfo() {
        System.out.println("----- Información del Jugador -----");
        System.out.println("Nombre   : " + nombre);
        System.out.println("Edad     : " + edad + " años");
        System.out.println("Altura   : " + altura + " m");
        System.out.println("Peso     : " + peso + " kg");
        System.out.println("Posición : " + posicion);
        System.out.println("Número   : " + numero);
        System.out.println("Equipo   : " + equipo);
        System.out.println("-----------------------------------");
    }
}

