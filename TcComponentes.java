/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tccomponentes;

/**
 *
 * @author user
 */
public class TcComponentes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        RopaDeportiva conjunto = new RopaDeportiva("Conjunto Deportivo");

        conjunto.agregar(new Calentador("Nike", 35));
        conjunto.agregar(new Calentador("Adidas", 40));

        conjunto.MostrarRopa();
        System.out.println("Precio total: $" + conjunto.getPrecio());
    }
    }
    

