package msi.videotheque.service.impl;

import msi.videotheque.model.Actor;
import msi.videotheque.repository.ActorRepository;
import msi.videotheque.service.ActorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActorServiceImpl implements ActorService {

	@Autowired
	private ActorRepository repository;

@Override
	public List<Actor> findAll(String search) {
		if (!"".equals(search)) {
			return repository.findByNameContainingIgnoreCase(search);
		}
		return repository.findAll();
	}

	@Override
	public Optional<Actor> findById(Long id) {
		return repository.findById(id);
	}

	@Override
	public Actor insert(Actor actor) {
		return repository.save(actor);
	}

	@Override
	public Actor update(Long id, Actor actor) {
		Optional<Actor> optionalActor = this.findById(id);
		if(optionalActor.isPresent()) {
			actor.setId(id);
			return repository.save(actor);
		}
		return null;
	}

	@Override
	public void delete(Long id) {
		Optional<Actor> actor = this.findById(id);
		if (actor.isPresent()) {
			repository.delete(actor.get());
		}
	}

}
