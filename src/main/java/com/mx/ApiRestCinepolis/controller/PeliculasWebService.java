package com.mx.ApiRestCinepolis.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCinepolis.model.Peliculas;
import com.mx.ApiRestCinepolis.service.PeliculasServ;
import com.mx.ApiRestCinepolis.service.PeliculasServImp;

@RestController
@RequestMapping(path = "api/v1")
@CrossOrigin
public class PeliculasWebService {
	
	@Autowired
	PeliculasServImp imp;
	
	// http://localhost:9000/api/v1/mostrar
	@GetMapping(path = "mostrar")
	public List<Peliculas> mostrar(){
		return imp.mostrarRegistros();
		
	}
	// http://localhost:9000/api/v1/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Peliculas pelicula){
		try {
			String respuesta = imp.guardar(pelicula);
			if (respuesta.equals("nombreYaExiste")) {
				return new ResponseEntity<String>("El nombre de la pelicula ya existe", HttpStatus.OK);				
			}else
				return new ResponseEntity<String>(pelicula.toString() + "\n se guardo correctamente", HttpStatus.CREATED);
			
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al guardar: "+ e.getMessage(), HttpStatus.OK);
		}
	}
	
	// http://localhost:9000/api/v1/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar(@RequestBody Peliculas pelicula){
		
		if (imp.buscar(pelicula.getIdPeliculas()) == null) {
			return new ResponseEntity<String>("No existe esa pelicula", HttpStatus.OK);
		}
		else
			return new ResponseEntity<Peliculas>(imp.buscar(pelicula.getIdPeliculas()), HttpStatus.CREATED);
	}
	
	// http://localhost:9000/api/v1/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Peliculas pelicula){
		try {
			boolean respuesta = imp.editar(pelicula);
			
			if(respuesta == false)
				return new ResponseEntity<String>("No existe ese id de pelicula", HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(pelicula, HttpStatus.CREATED);			
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al editar: "+ e.getMessage(), HttpStatus.OK);
		}
	}
	
	// http://localhost:9000/api/v1/eliminar
	@PostMapping(path = "eliminar")
	public ResponseEntity<String> eliminar(@RequestBody Peliculas pelicula){
		try {
			boolean respuesta = imp.eliminar(pelicula.getIdPeliculas());
			
			if (respuesta == false)
				return new ResponseEntity<String>("No existe ese id de pelicula", HttpStatus.OK);
			else
				return new ResponseEntity<String>("Eliminado correctamente", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al eliminar: "+ e.getMessage(), HttpStatus.OK);
		}
	}

	

}
