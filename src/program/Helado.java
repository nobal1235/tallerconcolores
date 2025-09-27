/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package program;

/**
 *
 * @author aula12
 */
public class Helado {
    
    private String sabor;
    private String tipo;       // cono, paleta, vaso
    private double precio;
    private String tamano;     // pequeño, mediano, grande

  
    public Helado(String sabor, String tipo, double precio, String tamano) {
        this.sabor = sabor;
        this.tipo = tipo;
        this.precio = precio;
        this.tamano = tamano;
    }

    
    public String getSabor() {
        return sabor;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public String getTamano() {
        return tamano;
    }

    // Setters
    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    
    public void mostrarInfo() {
        System.out.println("🍦 Helado:");
        System.out.println("Sabor  : " + sabor);
        System.out.println("Tipo   : " + tipo);
        System.out.println("Precio : $" + precio);
        System.out.println("Tamaño : " + tamano);
        System.out.println("-----------------------");
    }
}

