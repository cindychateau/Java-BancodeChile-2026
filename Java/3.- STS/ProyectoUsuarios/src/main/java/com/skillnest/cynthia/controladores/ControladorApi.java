package com.skillnest.cynthia.controladores;

import com.skillnest.cynthia.modelos.Curso;
import com.skillnest.cynthia.modelos.Usuario;
import com.skillnest.cynthia.servicios.Servicios;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController //Controlador que genera rutas, regresa es explícitamente lo que el método este devolviendo
@RequestMapping("/api") //Todas las rutas que tengo en este controlador van a comenzar con /api
public class ControladorApi {

    @Autowired
    private Servicios servicios;

    @GetMapping("/hola")
    public ResponseEntity<String> apiSaluda() {
        return new ResponseEntity<>("¡Hola desde mi API!", HttpStatus.ACCEPTED);
    }

    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> apiMuestraUsuarios() {
        List<Usuario> usuarios = servicios.obtenerTodosLosUsuarios();
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }

    @GetMapping("/cursos")
    public ResponseEntity<List<Curso>> apiMuestraCursos() {
        List<Curso> cursos = servicios.obtenerTodosLosCursos();
        return new ResponseEntity<>(cursos, HttpStatus.OK);
    }
}
