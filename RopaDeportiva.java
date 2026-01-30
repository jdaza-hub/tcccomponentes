/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tccomponentes;

import java.util.ArrayList;
import java.util.List;

public class RopaDeportiva implements CompoeneteRopa {

    private String tipo;
    private List<CompoeneteRopa> componentes = new ArrayList<>();

    public RopaDeportiva(String tipo) {
        this.tipo = tipo;
    }

    public void agregar(CompoeneteRopa c) {
        componentes.add(c);
    }

    @Override
    public void MostrarRopa() {
        System.out.println("Ropa Deportiva: " + tipo);
        for (CompoeneteRopa c : componentes) {
            c.MostrarRopa();
        }
    }

    @Override
    public double getPrecio() {
        double total = 0;
        for (CompoeneteRopa c : componentes) {
            total += c.getPrecio();
        }
        return total;
    }
}

  

/*private String Nombre;
    private List<ComponenteArchivo> archivos = new ArrayList();

    public Carpeta(String Nombre) {
        this.Nombre = Nombre;
    }
    
    public void Agregar(ComponenteArchivo Archivo){
       archivos.add(Archivo);
        
    }
    
    @Override
    public void Mostrar() {
        System.out.println("Carpeta: " + Nombre );
        for (ComponenteArchivo e : archivos) {
            e.Mostrar();
            
        }
 
    }

    @Override
    public int getTamaño() {
        int total = 0;
         for (ComponenteArchivo e : archivos) {
            e.Mostrar();
           total = total + e.getTamaño(); 
        }
        return total;
      
         
    }
    
}*/
