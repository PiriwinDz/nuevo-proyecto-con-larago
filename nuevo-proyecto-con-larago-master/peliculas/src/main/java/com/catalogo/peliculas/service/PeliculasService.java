package com.catalogo.peliculas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.catalogo.peliculas.model.Pelicula;
import com.catalogo.peliculas.repository.PeliculaRepository;
import java.util.List;
import java.util.Optional;
@Service

public class PeliculasService {
    @Autowired // crea el objeto automaticamente Spring
    private PeliculaRepository repository;

    
    public List <Pelicula> listar(){
        return repository.findAll();
    }

    // get buscar pelicula por titulo
    public Optional<Pelicula>buscarPorTitulo(String titulo){
        return repository.findByTituloIgnoreCase(titulo);
    }
    // get buscar por id
    public Optional<Pelicula>buscarPorId(Integer id){
        return repository.findById(id);
    }
    // get para buscar por genero 
    public List<Pelicula>buscarPorGenero(String genero){
        return repository.findByGenero(genero);
    }
    //get para buscar por año de estreno 
    public Optional<Pelicula>buscaranio(Integer anio){
        return repository.findByanio(anio);
    }
    //get buscar por actor
    public Optional<Pelicula>buscarPorActor(String actorPrincipal){
        return repository.findByactorPrincipal(actorPrincipal);
    }
}
