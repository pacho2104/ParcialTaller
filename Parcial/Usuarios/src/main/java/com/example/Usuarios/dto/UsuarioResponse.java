package com.example.Usuarios.dto;

public class UsuarioResponse {

    
    private final String nombre;

 
    public UsuarioResponse( String nombre) {

        this.nombre = nombre;
  
    }
 
    public String getNombre() {
        return nombre;
    }
    
}
