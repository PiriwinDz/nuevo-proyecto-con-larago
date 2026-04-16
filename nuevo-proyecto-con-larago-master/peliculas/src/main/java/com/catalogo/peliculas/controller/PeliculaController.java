package com.catalogo.peliculas.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;//permite la inyeccion automatica de dependencias
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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


    @GetMapping("/titulo/{titulo}")
    public Optional<Pelicula>buscarPorTitulo(@PathVariable String titulo) {
        return service.buscarPorTitulo(titulo);
    }
    
    @GetMapping("/id/{id}")
    public Optional <Pelicula>buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }
    
    @GetMapping("/genero/{genero}")
    public List<Pelicula>buscarPorGenero(@PathVariable String genero) {
        return service.buscarPorGenero(genero);
    }
    @GetMapping("/año/{anio}")
    public Optional <Pelicula>buscarPoranio(@PathVariable Integer anio) {
        return service.buscaranio(anio);
    }
    @GetMapping("/buscarActor/{actorPrincipal}")
    public Optional<Pelicula>buscarPorActor(@PathVariable String actorPrincipal) {
        return service.buscarPorTitulo(actorPrincipal);
    }
    
}
