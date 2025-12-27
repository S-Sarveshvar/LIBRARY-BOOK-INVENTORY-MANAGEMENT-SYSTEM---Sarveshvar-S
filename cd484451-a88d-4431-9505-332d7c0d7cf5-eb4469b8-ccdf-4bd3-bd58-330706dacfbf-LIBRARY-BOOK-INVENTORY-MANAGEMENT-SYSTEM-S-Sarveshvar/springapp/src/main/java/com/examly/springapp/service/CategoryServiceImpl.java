package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.model.Category;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;

    public CategoryServiceImpl(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    @Override
    public Category addCategory(Category category) { return categoryRepo.save(category); }

    @Override
    public List<Category> getAllCategories() { return categoryRepo.findAll(); }

    @Override
    public Category getCategoryById(Long id) { return categoryRepo.findById(id).orElse(null); }

    @Override
    public Category updateCategory(Long id, Category category) {
        return categoryRepo.findById(id).map(existing -> {
            existing.setCategoryName(category.getCategoryName());
            return categoryRepo.save(existing);
        }).orElse(null);
    }

    @Override
    public Page<Category> getCategoriesPage(Pageable pageable) { return categoryRepo.findAll(pageable); }

    @Override
    public void deleteCategory(Long id) { categoryRepo.deleteById(id); }
}
