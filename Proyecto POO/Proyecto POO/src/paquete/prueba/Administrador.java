/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.prueba;

/**
 *
 * @author flavi
 */

import java.util.Iterator;


public class Administrador extends Empleado {

    public Administrador(String rol, String login, String password, Gestion G1, int dni, String nombres, String apellidos) {
        super(rol, login, password, G1, dni, nombres, apellidos);
    }
    
    
    
    public Empleado CrearEmpleado(String rol, String login, String password, Gestion G1,int dni, String nombres, String apellidos)
    {
        if (rol.equalsIgnoreCase("Administrador"))
        {
            Administrador A1 = new Administrador(rol,login,password,G1,dni,nombres,apellidos);
            return A1;
        }
        
        else
        {
            Recepcionista R1 = new Recepcionista(rol,login,password,G1,dni,nombres,apellidos);
            return R1;
        }
        
    }
            
    public Empleado BuscarDni (int dni)
    {
       Iterator<Persona> puntero = G1.getArregloPersonas().iterator();
       while (puntero.hasNext())
       {
           Persona p = puntero.next();
           if (p instanceof Empleado)
           {
                Empleado e = (Empleado) p;
                if (e.getDni() == dni)
                {
                  return e;
                }
           }
       }
       return null;
    }

    public void EliminarEmpleado (int dni)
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
    
    public ServicioAd BuscarNombre (String nombre)
    {
       Iterator<ServicioAd> puntero = G1.getArregloServicios().iterator();
       while (puntero.hasNext())
       {
          
           ServicioAd s = puntero.next(); 
           
         
           if (s.getNomServ().equalsIgnoreCase(nombre))
           {
               return s; 
           }
       }
       return null;
    }
    
      public void CrearServicio(String nombre, float precio)
    {
        ServicioAd S1 = new ServicioAd(nombre,precio);
        G1.getArregloServicios().add(S1);
    }
            
   public void ModificarServicio(ServicioAd S1, String nombre, float precio)
    {
       S1.setNomServ(nombre);
       S1.setPrecio(precio);
    }
    
    public void EliminarServicio (String nombre)
    {
        Iterator<ServicioAd> puntero = G1.getArregloServicios().iterator();

        while (puntero.hasNext())
        {
            if (puntero.next().getNomServ().equalsIgnoreCase(nombre))
            {
                puntero.remove();
            }
        }
    }
    
    public Habitacion BuscarHabitacion (int num)
    {
       Iterator<Habitacion> puntero = G1.getArregloHabitaciones().iterator();
       while (puntero.hasNext())
       {
           Habitacion h = puntero.next();
            if (h.getNum() == num)
            {
                return h;
            }
           
       }
       return null;
    }
       public void CrearHabitacion(int numero, int capacidad, float precio, String tipo)
    {
        Habitacion H1 = new Habitacion(numero,capacidad, precio, tipo);
        G1.getArregloHabitaciones().add(H1);
    }

      
    
    public void EliminarHabitacion(int numero)
    {
        Iterator<Habitacion> puntero = G1.getArregloHabitaciones().iterator();
       while (puntero.hasNext())
       {
           if (puntero.next().getNum()==numero)
            {
                puntero.remove();
            }
        }
    }
            
}
