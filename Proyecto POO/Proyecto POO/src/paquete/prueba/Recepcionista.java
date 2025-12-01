/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.prueba;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.JOptionPane;

/**
 *
 * @author pedro
 */
public class Recepcionista extends Empleado 
{

    public Recepcionista(String rol, String login, String password, Gestion G1, int dni, String nombres, String apellidos) {
        super(rol, login, password, G1, dni, nombres, apellidos);
    }

    public Huesped BuscarDni (int dni)
    {
       Iterator<Persona> puntero = G1.getArregloPersonas().iterator();
       while (puntero.hasNext())
       {
           Persona p = puntero.next();
           if (p instanceof Huesped)
           {
                Huesped h = (Huesped) p;
                if (h.getDni() == dni)
                {
                  return h;
                }
           }
       }
       return null;
    }
    
    public Huesped CrearHuesped(int ncontacto, int dni, String nombres, String apellidos)
    {
        Huesped H1 = new Huesped(ncontacto,dni,nombres,apellidos);
        G1.getArregloPersonas().add(H1);
        return H1;
    }

    
    public void EliminarHuesped (int dni)
    {
        Iterator<Persona> puntero = G1.getArregloPersonas().iterator();
        while (puntero.hasNext())
        {
            if (puntero.next().getDni() == dni)
            {
                puntero.remove();
            }
        }
    }

    public void CrearReservacion(LocalDate fechaini, LocalDate fechafin, String tipohabitacion)
    {
         Iterator<Habitacion> puntero = G1.getArregloHabitaciones().iterator();
         while (puntero.hasNext())
        {
        if (G1.VerInfoDisponibilidad(fechaini, fechafin, puntero.next()))
        {
            Reservacion R1 = new Reservacion(fechaini, fechafin,tipohabitacion)  ;
            G1.getArregloReservaciones().add(R1);
            break;
        }
        
        }
        
    }
    
    public void CheckIn(Reservacion R1) {
    Iterator<Habitacion> puntero = G1.getArregloHabitaciones().iterator();

    while (puntero.hasNext()) {
        Habitacion hab = puntero.next();  // solo una vez

        if (G1.VerInfoDisponibilidad(R1.getFechaini(), R1.getFechafin(), hab)) {
            Estadia E1 = new Estadia(R1.getH1(), hab);
            G1.getArregloEstadias().add(E1);
            break;
        }
    }
}
    
    public void CheckOut(Reservacion res, Estadia E1)
    {
        
        Iterator<ServicioAd> puntero1 = E1.getServiciosconsumidos().iterator();
        float Preciocons = 0;
        float PrecioFin = 0;
        while (puntero1.hasNext())
        {
            Preciocons += puntero1.next().getPrecio();
        }
        
        long difDiasLong = ChronoUnit.DAYS.between(res.getFechaini(), res.getFechafin());
        int difDiasInt = (int)difDiasLong;
        
        PrecioFin = E1.getHabitacion().getPrecioXNoche()*(difDiasInt) + Preciocons;
            
        EliminarHuesped(E1.getTitular().getDni());
        
        G1.getArregloEstadias().remove(E1);
        
    
    }
    
    public void RegistrarConsumo(ServicioAd servicio, Huesped huesped)
{
    Iterator<Estadia> puntero = G1.getArregloEstadias().iterator();

    while (puntero.hasNext())
    {
        Estadia e = puntero.next();   // ← una sola vez
        if (e.getTitular() == huesped)  // si siempre usas la misma instancia de Huesped, == está ok
        {
            e.getServiciosconsumidos().add(servicio);
            break; // si solo debería haber una estadía por huésped, puedes romper aquí
        }
    }
}
    

      
    
}