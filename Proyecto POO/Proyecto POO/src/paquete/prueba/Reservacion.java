/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.prueba;


import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pedro
 */
public class Reservacion {
    private LocalDate fechaini;
    private LocalDate fechafin;
    private String tipohabitacion;
    private Huesped h1;

    public Reservacion(LocalDate fechaini, LocalDate fechafin, String tipohabitacion) {
        this.fechaini = fechaini;
        this.fechafin = fechafin;
        this.tipohabitacion = tipohabitacion;
    }

    public LocalDate getFechaini() {
        return fechaini;
    }

    public void setFechaini(LocalDate fechaini) {
        this.fechaini = fechaini;
    }

    public LocalDate getFechafin() {
        return fechafin;
    }

    public void setFechafin(LocalDate fechafin) {
        this.fechafin = fechafin;
    }

    public String getTipohabitacion() {
        return tipohabitacion;
    }

    public void setTipohabitacion(String tipohabitacion) {
        this.tipohabitacion = tipohabitacion;
    }

    public Huesped getH1() {
        return h1;
    }

    public void setH1(Huesped h1) {
        this.h1 = h1;
    }
    
    
}