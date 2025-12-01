/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.prueba;

import java.util.ArrayList;

/**
 *
 * @author diego
 */
public class Estadia {
    private Huesped titular;
    private Habitacion habitacion;
    private ArrayList<ServicioAd> serviciosconsumidos;

    public Estadia(Huesped titular, Habitacion habitacion) {
        this.titular = titular;
        this.habitacion = habitacion;
    }

    public Huesped getTitular() {
        return titular;
    }

    public void setTitular(Huesped titular) {
        this.titular = titular;
    }

   

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    public ArrayList<ServicioAd> getServiciosconsumidos() {
        return serviciosconsumidos;
    }

    public void setServiciosconsumidos(ArrayList<ServicioAd> serviciosconsumidos) {
        this.serviciosconsumidos = serviciosconsumidos;
    }
    
    
}
