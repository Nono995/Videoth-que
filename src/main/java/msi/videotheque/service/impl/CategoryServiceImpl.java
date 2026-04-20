package msi.videotheque.service.impl;

import msi.videotheque.model.Category;
import msi.videotheque.repository.CategoryRepository;
import msi.videotheque.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

	@Autowired
	private CategoryRepository repository;
	
	@Override
	public List<Category> findAll(String search) {
		if (! "".equals(search))
			return repository.findByNameContainingIgnoreCase(search);
		else
			return repository.findAll();
	}
	
	@Override
	public Optional<Category> findById (Long id) {
		return repository.findById(id);
	}
	
	@Override
	public Category insert(Category category) {
		return repository.save(category);
	}
	
	@Override
	public Category update(Long id, Category category) {
		Optional<Category> optionalCategory = this.findById(id);
		if(optionalCategory.isPresent()) {
			category.setId(id);
			return repository.save(category);
		}
		return null;
	}
	
	@Override
	public void delete(Long id) {
		Optional<Category> category = this.findById(id);
		if (category.isPresent()) {
			repository.delete(category.get());
		}
	}

}

