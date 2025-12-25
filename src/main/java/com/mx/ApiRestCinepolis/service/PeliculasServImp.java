package com.mx.ApiRestCinepolis.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepolis.model.Peliculas;
import com.mx.ApiRestCinepolis.model.dao.PeliculasDao;

@Service
public class PeliculasServImp implements PeliculasServ {

	//INYECCION DE DEPENDENCIA	
	@Autowired
	PeliculasDao peliculasDao;
	
	@Transactional(readOnly = true)
	@Override
	public List<Peliculas> mostrarRegistros() {
		// TODO Auto-generated method stub
		return peliculasDao.findAll();
	}

	
	@Override
	public String guardar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		
		for (Peliculas p:mostrarRegistros()) {
			if (p.getNombre().equals(pelicula.getNombre())) {
				return "nombreYaExiste";
			} 
											
		}
		peliculasDao.save(pelicula);
		return "guardado";
	}

	@Override
	public Peliculas buscar(Integer idPelicula) {
		// TODO Auto-generated method stub
		return peliculasDao.findById(idPelicula).orElse(null);
	}
	
	@Transactional
	@Override
	public boolean editar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		if (buscar(pelicula.getIdPeliculas()) == null)
			return false;
		else {
			peliculasDao.save(pelicula);
			return true;
		}
		
	}
	
	@Transactional
	@Override
	public boolean eliminar(Integer idPelicula) {
		// TODO Auto-generated method stub
		
		if (buscar(idPelicula) == null) {
			return false;
		}
		else {
			peliculasDao.deleteById(idPelicula);
			return true;
		}
			
	}

}
