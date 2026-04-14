package com.catalogo.peliculas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity //Indica que esta clase es una entidad que se mapeara a una tabla en BD
@Table(name="pelicula")//Define el nombre de la tabla en base de datos 
@Data//Genera automaticamente getters, setter, toString, equals y hashcode
@NoArgsConstructor//genera un constructor vacio (necesario JPA)
@AllArgsConstructor// genera un contrsutctor con todos los atributos

public class Pelicula {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;


    @NotBlank(message= "El titulo no puede estar vacio")
    @Column(nullable = false, length = 100)
    private String titulo;

    @NotBlank(message = "El genero no puede estar vacio")
    private String genero;

    @Min(value = 1999, message = "El año debe ser mayor a 1999")
    @NotNull(message = "El anio no puede ser nulo")
    private Integer anio;

    @NotBlank(message = "El actor principal no puede estar vacio")
    private String actorPrincipal;
}
