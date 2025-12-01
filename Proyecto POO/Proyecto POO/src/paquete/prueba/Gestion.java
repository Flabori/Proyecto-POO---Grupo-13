    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.prueba;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;


/**
 *
 * @author flavi
 */
public class Gestion  {
    private ArrayList<Persona> arregloPersonas = new ArrayList<>();
    private ArrayList<Habitacion> arregloHabitaciones = new ArrayList<>();
    private ArrayList<ServicioAd> arregloServicios = new ArrayList<>();
    private ArrayList<Reservacion> arregloReservaciones = new ArrayList<>();
    private ArrayList<Estadia> arregloEstadias = new ArrayList<>();

    public Gestion() {
    }
    
    

    public ArrayList<Persona> getArregloPersonas() {
        return arregloPersonas;
    }

    public void setArregloPersonas(ArrayList<Persona> arregloPersonas) {
        this.arregloPersonas = arregloPersonas;
    }

    public ArrayList<Habitacion> getArregloHabitaciones() {
        return arregloHabitaciones;
    }

    public void setArregloHabitaciones(ArrayList<Habitacion> arregloHabitaciones) {
        this.arregloHabitaciones = arregloHabitaciones;
    }

    public ArrayList<ServicioAd> getArregloServicios() {
        return arregloServicios;
    }

    public void setArregloServicios(ArrayList<ServicioAd> arregloServicios) {
        this.arregloServicios = arregloServicios;
    }

    public ArrayList<Reservacion> getArregloReservaciones() {
        return arregloReservaciones;
    }

    public void setArregloReservaciones(ArrayList<Reservacion> arregloReservaciones) {
        this.arregloReservaciones = arregloReservaciones;
    }

    public ArrayList<Estadia> getArregloEstadias() {
        return arregloEstadias;
    }

    public void setArregloEstadias(ArrayList<Estadia> arregloEstadias) {
        this.arregloEstadias = arregloEstadias;
    }

    
    public boolean VerInfoDisponibilidad(LocalDate fechaini, LocalDate fechafin, Habitacion habit)
    {
        Iterator<LocalDate> puntero1 = habit.getFechaini().iterator();
        Iterator<LocalDate> puntero2 = habit.getFechafin().iterator();
        
        while (puntero1.hasNext())
        {
            if(fechafin.isAfter(puntero1.next()) && fechaini.isBefore(puntero2.next()))
            {
                return false;
            }
        }
        return true;
        
    }
    
    public Empleado autenticar(String usuario, String contraseña) 
    {
        if (arregloPersonas != null) 
        {
            for (Persona p :  arregloPersonas) 
            {
                if (p instanceof Empleado) 
                {
                    Empleado emp = (Empleado) p;
                    if (emp.iniciarSesion(usuario, contraseña)) 
                    {
                        return emp;
                    }
                }
            }
        }
        return null;
    }
    

         
}
