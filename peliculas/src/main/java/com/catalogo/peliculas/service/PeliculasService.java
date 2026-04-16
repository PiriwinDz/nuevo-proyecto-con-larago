package com.catalogo.peliculas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.catalogo.peliculas.model.Pelicula;
import com.catalogo.peliculas.repository.PeliculaRepository;
import java.util.List;
@Service

public class PeliculasService {
    @Autowired // crea el objeto automaticamente Spring
    private PeliculaRepository repository;


    public List <Pelicula> listar(){
        return repository.findAll();
    }
}
