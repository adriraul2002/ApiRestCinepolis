package com.mx.ApiRestCinepolis.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="PELICULAS")
//ENCAPSULAMIENTO
@Data
public class Peliculas {
	
	//MAPEO DE LOS CAMPOS DE LA TABLA
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ID_PELICULAS", columnDefinition = "NUMBER", nullable = false)
	private Integer idPeliculas;
	
	@Column(name = "NOMBRE", columnDefinition = "VARCHAR2(90)", nullable = false)
	private String nombre;
	
	@Column(name = "PRECIO", columnDefinition = "NUMBER", nullable = false)
	private Float precio;
	
	@Column(name = "STOCK", columnDefinition = "NUMBER", nullable = true)
	private Integer stock;
	
	@Column(name = "FECHA_LANZAM", columnDefinition = "DATE", nullable = true)
	private LocalDate fechaLanzam;
	
}
