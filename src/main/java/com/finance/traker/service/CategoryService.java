package com.finance.traker.service;

import com.finance.traker.dto.CategoryRequest;
import com.finance.traker.dto.CategoryResponse;
import com.finance.traker.entity.Category;
import com.finance.traker.entity.User;
import com.finance.traker.entity.enums.CategoryType;
import com.finance.traker.exception.DuplicateResourceException;
import com.finance.traker.exception.IllegalOperationException;
import com.finance.traker.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    //mapeo con la entidad -> response
    private CategoryResponse mapToResponse(Category category){
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setId(category.getId());
        categoryResponse.setName(category.getName());
        categoryResponse.setType(category.getCategoryType().toString());
        categoryResponse.setColor(category.getColor());
        categoryResponse.setIcon(category.getIcon());
        categoryResponse.setDefault(category.getDefault());
        return categoryResponse;

    }
    //mapeo con la request -> entidad
    private Category mapToEntity(CategoryRequest request, User user){
        Category category = new Category();
        category.setName(request.getName());
        category.setCategoryType(CategoryType.valueOf(request.getType().toUpperCase()));
        category.setColor(request.getColor());
        category.setIcon(request.getIcon());
        category.setDefault(false);
        category.setUser(user);
        return category;
    }
    //Listar todos
    @Transactional(readOnly = true)
    public List<CategoryResponse> listCategories(User user) {
        return categoryRepository.findAllByUserIncludingDefault(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    //crear una nueva categoria
    @Transactional
    public CategoryResponse createCategory(CategoryRequest request, User user){
        boolean exists = categoryRepository.existsByNameAndTypeIncludingDefault(
                request.getName(),
                CategoryType.valueOf(request.getType().toUpperCase()),
                user.getId()
        );
        if (exists) {
            throw new DuplicateResourceException("Ya tienes una categoría con ese nombre o ya existe como predeterminada");
        }
        Category category = mapToEntity(request,user);
        Category saved = categoryRepository.save(category);
        return mapToResponse(saved);
    }

    //Actualizar
    @Transactional
    public Optional<CategoryResponse> update (Long id, CategoryRequest request, User user){
        return categoryRepository.findById(id)
                .map(category -> {
                    //categorias por default no se modifican
                    if(category.getDefault()){
                        throw new IllegalOperationException("No puedes modificar una categoría predeterminada");
                    }
                    //pertenencia usuario
                    if(category.getUser() == null || !category.getUser().getId().equals(user.getId())){
                        throw  new IllegalOperationException("No puedes modificar una categoría que no te pertenece");
                    }

                    category.setName(request.getName());
                    category.setCategoryType(CategoryType.valueOf(request.getType().toUpperCase()));
                    category.setColor(request.getColor());
                    category.setIcon(request.getIcon());
                    return mapToResponse(category);
                });

    }

    //Eliminar
    @Transactional
    public boolean deleteCategory(Long id, User user){
        return categoryRepository.findById(id)
                .map(category -> {
                    if(category.getDefault()){
                        throw new IllegalOperationException("No puedes modificar una categoría predeterminada");
                    }
                    //pertenencia usuario
                    if(category.getUser() == null || !category.getUser().getId().equals(user.getId())){
                        throw new IllegalOperationException("No puedes modificar una categoría que no te pertenece");
                    }

                    categoryRepository.delete(category);
                    return true;
                })
                .orElseThrow(() -> new IllegalOperationException("La categoría no existe"));
    }
}
