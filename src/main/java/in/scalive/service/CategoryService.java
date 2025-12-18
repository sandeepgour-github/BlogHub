package in.scalive.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.scalive.entity.Category;
import in.scalive.exception.ResourceAlreadyExistException;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.CategoryRepository;

@Service
public class CategoryService {

    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id "+id));
    }

    public Category createCategory(Category category) {
        if (categoryRepository.existsByCatName(category.getCatName())) {
            throw new ResourceAlreadyExistException("Category already exists");
        }
        return categoryRepository.save(category);
    }

    public Category updateCategory(Long id, Category updatedCategory) {
        Category category = getCategoryById(id);
        category.setCatName(updatedCategory.getCatName());
        category.setDescr(updatedCategory.getDescr());
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
