package com.catalogo.peliculas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;//permite la inyeccion automatica de dependencias
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.catalogo.peliculas.service.PeliculasService;
import com.catalogo.peliculas.model.Pelicula;


@RestController
@RequestMapping("/peliculas")
public class PeliculaController {
    
    @Autowired
    private PeliculasService service;
    // se inyecta el serivico para acceder a la logica del negocio

    // get : listar todas las peliculas
    @GetMapping("/listar")
    public List<Pelicula> listar(){
        return service.listar();
    }
}
