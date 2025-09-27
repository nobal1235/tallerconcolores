/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package program;

/**
 *
 * @author aula12
 */
public class Banco {
    
    private String nombre;
    private String direccion;
    private String ciudad;
    private int cantidadClientes;
    private double fondosTotales;

   
    public Banco(String nombre, String direccion, String ciudad, int cantidadClientes, double fondosTotales) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.cantidadClientes = cantidadClientes;
        this.fondosTotales = fondosTotales;
    }

    
    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getCantidadClientes() {
        return cantidadClientes;
    }

    public double getFondosTotales() {
        return fondosTotales;
    }

    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setCantidadClientes(int cantidadClientes) {
        this.cantidadClientes = cantidadClientes;
    }

    public void setFondosTotales(double fondosTotales) {
        this.fondosTotales = fondosTotales;
    }


    public void mostrarInfo() {
        System.out.println("🏦 Banco:");
        System.out.println("Nombre             : " + nombre);
        System.out.println("Dirección          : " + direccion);
        System.out.println("Ciudad             : " + ciudad);
        System.out.println("Clientes registrados: " + cantidadClientes);
        System.out.println("Fondos totales     : $" + fondosTotales);
        System.out.println("--------------------------------");
    }
}

