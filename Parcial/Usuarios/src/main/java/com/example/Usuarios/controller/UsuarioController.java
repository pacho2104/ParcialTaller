package com.example.Usuarios.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Usuarios.constans.RoutesConstant;
import com.example.Usuarios.dto.UsuarioRequest;
import com.example.Usuarios.dto.UsuarioResponse;
import com.example.Usuarios.service.UsuarioService;



@RestController
@RequestMapping(RoutesConstant.API_BASE)
public class UsuarioController {

    @Autowired
    UsuarioService authService;

    Logger logger = LoggerFactory.getLogger(UsuarioController.class);
    @PostMapping(RoutesConstant.USUARIO_LOGIN)
    public ResponseEntity<?> post(@RequestBody UsuarioRequest request) throws Exception {
        logger.info("Post: Username {} - Password {}", request.getNombre(), request.getClave());

          if (!authService.validatedCredentials(request.getNombre(), request.getClave())) {
            return new ResponseEntity<String>("INVALID_CREDENTIALS", HttpStatus.UNAUTHORIZED);
        }
    
        UsuarioResponse response = new UsuarioResponse(request.getNombre());

        return ResponseEntity.ok(response);
    }

    
}
