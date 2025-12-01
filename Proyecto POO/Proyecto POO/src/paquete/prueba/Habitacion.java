package paquete.prueba;

import java.time.LocalDate;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author flavi
 */
public class Habitacion {
    private int num;
    private int capacidadMax;
    private float precioXNoche;
    private String tipo;
    private String estadoHabitacion;
    private ArrayList<LocalDate> fechaini = new ArrayList<>();
    private ArrayList<LocalDate> fechafin = new ArrayList<>();

    public Habitacion(int num, int capacidadMax, float precioXNoche, String tipo) {
        this.num = num;
        this.capacidadMax = capacidadMax;
        this.precioXNoche = precioXNoche;
        this.tipo = tipo;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int getCapacidadMax() {
        return capacidadMax;
    }

    public void setCapacidadMax(int capacidadMax) {
        this.capacidadMax = capacidadMax;
    }

    public float getPrecioXNoche() {
        return precioXNoche;
    }

    public void setPrecioXNoche(float precioXNoche) {
        this.precioXNoche = precioXNoche;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstadoHabitacion() {
        return estadoHabitacion;
    }

    public void setEstadoHabitacion(String estadoHabitacion) {
        this.estadoHabitacion = estadoHabitacion;
    }

    public ArrayList<LocalDate> getFechaini() {
        return fechaini;
    }

    public void setFechaini(ArrayList<LocalDate> fechaini) {
        this.fechaini = fechaini;
    }

    public ArrayList<LocalDate> getFechafin() {
        return fechafin;
    }

    public void setFechafin(ArrayList<LocalDate> fechafin) {
        this.fechafin = fechafin;
    }

    

    
    
    

    
    
}
