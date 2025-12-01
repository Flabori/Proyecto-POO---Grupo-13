/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete.prueba;


public class Empleado extends Persona implements Autenticador {
    protected String rol;
    protected String login;
    protected String password;
    protected Gestion G1;

    public Empleado(String rol, String login, String password, Gestion G1, int dni, String nombres, String apellidos) {
        super(dni, nombres, apellidos);
        this.rol = rol;
        this.login = login;
        this.password = password;
        this.G1 = G1;
    }


    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Gestion getG1() {
        return G1;
    }

    public void setG1(Gestion G1) {
        this.G1 = G1;
    }

    @Override
    public boolean iniciarSesion(String usuario, String contraseña) {
       return this.login.equals(usuario) && this.password.equals(contraseña);
    }

}

