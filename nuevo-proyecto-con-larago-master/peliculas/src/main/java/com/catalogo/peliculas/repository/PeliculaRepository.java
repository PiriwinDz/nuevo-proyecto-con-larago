package com.catalogo.peliculas.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.catalogo.peliculas.model.Pelicula;



@Repository// indica que esta interfaz es un componente de acceso a datos
 // se usa "interface " porque asi lo ocupa spring data JPA
 // genera automaticamente
public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {
    //buscar por titulo
    Optional<Pelicula>findByTituloIgnoreCase(String titulo);
    List<Pelicula>findByGenero(String genero);
    Optional<Pelicula>findByanio(Integer anio);
    Optional<Pelicula>findByactorPrincipal(String actorPrincipal);
}   
