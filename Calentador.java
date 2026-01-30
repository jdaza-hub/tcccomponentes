/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tccomponentes;

/**
 *
 * @author user
 */
public class Calentador implements CompoeneteRopa{
private String Marca;
private int Precio;

    public Calentador(String Marca, int Precio) {
        this.Marca = Marca;
        this.Precio = Precio;
    }

    

  


    @Override
    public void MostrarRopa() {
       System.out.println("Calentador: " + Marca + " - Precio: $" + Precio);
    }

    @Override
    public double getPrecio() {
        return Precio;
    }
    
}

/*public class Archivo implements ComponenteArchivo{
   private String Nombre;
   private int Tamaño;

    public Archivo(String Nombre, int Tamaño) {
        this.Nombre = Nombre;
        this.Tamaño = Tamaño;
    }

   
    @Override
    public void Mostrar() {
        System.out.println("Archivo: " + Nombre + " - Tamaño"  + Tamaño + "KB");
        
    }

    @Override
    public int getTamaño() {
        
       return Tamaño;
    } */