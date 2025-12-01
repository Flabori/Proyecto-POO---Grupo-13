/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.prueba;

/**
 *
 * @author flavi
 */
public class ServicioAd {
    private String nomServ;
    private float precio;

    public ServicioAd(String nomServ, float precio) {
        this.nomServ = nomServ;
        this.precio = precio;
    }

    public String getNomServ() {
        return nomServ;
    }

    public void setNomServ(String nomServ) {
        this.nomServ = nomServ;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }
    
    
}
