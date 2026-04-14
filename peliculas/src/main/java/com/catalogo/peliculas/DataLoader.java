package com.catalogo.peliculas;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.catalogo.peliculas.model.Pelicula;
import com.catalogo.peliculas.repository.PeliculaRepository;
import org.springframework.boot.CommandLineRunner;

@Configuration
public class DataLoader {
    @Bean//indica que se ejecutara al iniciar la aplicacion
    CommandLineRunner init(PeliculaRepository repository){
    return args ->{
        if(repository.count()==0){
            repository.save(new Pelicula(null,"gladiador","accion", 2000, "russell crowe"));
            repository.save(new Pelicula(null,"El señor de los anillos","fantasia", 2001, "elijah wood"));
            repository.save(new Pelicula(null,"batman el caballero de la noche","accion", 2009, "christian bale"));
            repository.save(new Pelicula(null,"avenger","accion", 20012, "robert downey jr"));
            repository.save(new Pelicula(null,"interstellar","ciencia ficcion", 20014, "mathew mconaughey"));
            repository.save(new Pelicula(null,"parasitos","drama", 2019, "song kang ho "));
            
                }
        };

    }
}