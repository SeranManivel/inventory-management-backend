package com.inventory_managment_system.service;

import com.inventory_managment_system.dto.CategoryRequest;
import com.inventory_managment_system.dto.CategoryResponse;
import com.inventory_managment_system.entity.Category;
import com.inventory_managment_system.repository.CategoryRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.inventory_managment_system.repository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    // Create Category
    public CategoryResponse createCategory(CategoryRequest request) {

        if (categoryRepository.existsByName(request.getName())) {
            throw new RuntimeException("Category already exists");
        }

        Category category = Category.builder()
                .name(request.getName())
                .discription(request.getDiscription())
                .build();

        Category savedCategory = categoryRepository.save(category);

        return mapToResponse(savedCategory);
    }

    // Get All Categories
    public List<CategoryResponse> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Convert Entity to Response DTO
    private CategoryResponse mapToResponse(Category category) {

        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .discription(category.getDiscription())
                .build();
    }

    // Get Category By ID
    public CategoryResponse getCategoryById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Category not found with id: " + id));

        return mapToResponse(category);
    }

    // update category
    public CategoryResponse updateCategory(Long id, CategoryRequest request){
        Category category = categoryRepository.findById(id).
                orElseThrow(()-> new RuntimeException("Category Not found with id : "+id));

        if(!category.getName().equals(request.getName()) && categoryRepository.existsByName(request.getName())){
            throw new RuntimeException("Category Already exists");
        }

        category.setName(request.getName());
        category.setDiscription(request.getDiscription());

        Category updatedCategory = categoryRepository.save(category);

        return mapToResponse(updatedCategory);
    }

    // Delete Category
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Category not found with id: " + id));

        if (productRepository.existsByCategoryId(id)) {
            throw new RuntimeException(
                    "Cannot delete category because products are using it"
            );
        }

        categoryRepository.delete(category);
    }
}