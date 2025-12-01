/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.prueba;

/**
 *
 * @author flavi
 */
public class Huesped extends Persona {
    private int contacto;

    public Huesped(int contacto, int dni, String nombres, String apellidos) {
        super(dni, nombres, apellidos);
        this.contacto = contacto;
    }

    public int getContacto() {
        return contacto;
    }

    public void setContacto(int contacto) {
        this.contacto = contacto;
    }
    
    
    
    
}
