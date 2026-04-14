package com.catalogo.peliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.catalogo.peliculas.model.Pelicula;

@Repository// indica que esta interfaz es un componente de acceso a datos
 // se usa "interface " porque asi lo ocupa spring data JPA
 // genera automaticamente
public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {

}
