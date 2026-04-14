package com.cineflix.business;


import com.cineflix.infrastructure.entity.Category;
import com.cineflix.infrastructure.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;


    public List<Category> findAll() {
        return repository.findAll();
    }

    public Category saveCategory(Category category) {
        return repository.save(category);
    }

    public Optional<Category> findById(long id) {
        return repository.findById(id);
    }

    public void deleteCategory(long id) {
        repository.deleteById(id);
    }


}
