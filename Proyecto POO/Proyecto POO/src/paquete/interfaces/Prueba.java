/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.interfaces;
import paquete.prueba.*;

/**
 *
 * @author Pedro
 */
public class Prueba {
  
    public static void main(String[] args) {
    Gestion g1 = new Gestion();  
    Administrador admingen = new Administrador("Administrador", "Flabori", "Dios", g1, 70597430,"Flavia", "Bocanegra Rivera");
    Recepcionista recepgen = new Recepcionista ("Recepcionista", "Ceci", "Mini", g1, 60771798, "Cecilia","Florez de Jauregui");
    g1.getArregloPersonas().add(admingen);
    g1.getArregloPersonas().add(recepgen);
    Pantalla p = new Pantalla(g1);
    p.setVisible(true);
    
}  
  
}
