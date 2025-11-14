package com.example.Usuarios.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Usuarios.model.UsuarioModel;
import com.example.Usuarios.repository.IUsuarioRepository;



@Service
public class UsuarioService {

    @Autowired
    IUsuarioRepository authRepository;

     public List<UsuarioModel>  getAcces() {
       
        return (List<UsuarioModel>) authRepository.findAll();
    }

    public Boolean validatedCredentials(String nombre, String clave) {
        List<UsuarioModel> result = (List<UsuarioModel>) authRepository.findAll();
        List<UsuarioModel> resultFilter = result.stream()
                .filter(t -> t.getNombre().equals(nombre) && t.getClave().equals(clave))
                .collect(Collectors.toList());
        if (null == resultFilter || resultFilter.isEmpty()) {
            return false;
        }
        return true;
    }




    
}
