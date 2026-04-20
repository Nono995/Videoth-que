package msi.videotheque.service.impl;

import msi.videotheque.model.Film;
import msi.videotheque.repository.FilmRepository;
import msi.videotheque.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FilmServiceImpl implements FilmService {

	@Autowired
	private FilmRepository repository;

	// Récupère tous les films ou effectue une recherche par titre si le paramètre search est fourni
	@Override
	public List<Film> findAll(String search) {
		if (! "".equals(search))
			return repository.findByTitleContainingIgnoreCase(search);
		else
			return repository.findAll();
	}
	
	// Recherche un film par son identifiant unique (ID)
	@Override
	public Optional<Film> findById (Long id) {
		return repository.findById(id);
	}
	
	// Insère un nouveau film dans la base de données
	@Override
	public Film insert(Film film) {
		return repository.save(film);
	}
	
	// Met à jour un film existant en s'assurant que l'ID passé correspond à l'entité
	@Override
	public Film update(Long id, Film film) {
		Optional<Film> optionalFilm = this.findById(id);
		if(optionalFilm.isPresent()) {
			film.setId(id); // On force l'ID pour être sûr de faire un UPDATE et non un INSERT
			return repository.save(film);
		}
		return null;
	}
	
	// Supprime un film par son ID si celui-ci existe dans la base
	@Override
	public void delete(Long id) {
		Optional<Film> film = this.findById(id);
		if (film.isPresent()) {
			repository.delete(film.get());
		}
	}
}

