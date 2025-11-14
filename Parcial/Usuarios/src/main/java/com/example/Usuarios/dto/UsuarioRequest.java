package com.example.Usuarios.dto;

public class UsuarioRequest {

      private String nombre;
    private String clave;
 
    public UsuarioRequest() {
 
    }
 
    public UsuarioRequest(String nombre, String clave) {
        this.setNombre(nombre);
        this.setClave(clave);
    }
 
    public String getClave() {
        return clave;
    }
 
    public void setClave(String clave) {
        this.clave = clave;
    }
 
    public String getNombre() {
        return nombre;
    }
 
    public void setNombre(String username) {
        this.nombre = username;
    }
    
    
}
