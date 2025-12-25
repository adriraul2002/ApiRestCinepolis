package com.mx.ApiRestCinepolis.service;

import java.util.List;
import java.util.Optional;

import com.mx.ApiRestCinepolis.model.Peliculas;

public interface PeliculasServ {

		public List<Peliculas> mostrarRegistros();
		
		public String guardar(Peliculas pelicula);
		
		public Peliculas buscar(Integer idPelicula);
		
		public boolean editar(Peliculas pelicula);
		
		public boolean eliminar(Integer idPelicula);
}
