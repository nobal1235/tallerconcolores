/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package program;

/**
 *
 * @author aula12
 */
public class Program {

    public static void main(String[] args) {

        
        Jugador jugador1 = new Jugador(
            "Luis Fernández",
            27,
            1.98,
            90.0,
            "Alero",
            9,
            "Panteras del Sur"
        );
        jugador1.mostrarInfo();

        
        Helado helado1 = new Helado(
            "Vainilla",
            "Vaso",
            3.0,
            "Mediano"
        );
        helado1.mostrarInfo();

        
        Banco banco1 = new Banco(
            "Banco Unión",
            "Calle 45 #123",
            "Madrid",
            20000,
            10000000.0
        );
        banco1.mostrarInfo();
    }
}

