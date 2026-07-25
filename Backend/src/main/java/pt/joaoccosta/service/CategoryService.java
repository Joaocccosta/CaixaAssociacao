package pt.joaoccosta.service;

import pt.joaoccosta.model.Category;
import pt.joaoccosta.dto.CategoryRequest;
import pt.joaoccosta.dto.CategoryResponse;
import pt.joaoccosta.repositorie.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponse create(CategoryRequest request) {
        Category category = Category.builder()
                .name(request.getName())
                .sortOrder(request.getSortOrder())
                .active(true)
                .build();
        Category saved = categoryRepository.save(category);
        return mapToResponse(saved);
    }

    public List<CategoryResponse> list(Boolean includeInactive) {
        List<Category> categories;
        if (includeInactive != null && includeInactive) {
            categories = categoryRepository.findAll();
        } else {
            categories = categoryRepository.findByActiveOrderBySortOrder(true);
        }
        return categories.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CategoryResponse getById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + id));
        return mapToResponse(category);
    }

    public CategoryResponse update(Integer id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + id));
        category.setName(request.getName());
        category.setSortOrder(request.getSortOrder());
        Category updated = categoryRepository.save(category);
        return mapToResponse(updated);
    }

    public CategoryResponse deactivate(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + id));
        category.setActive(false);
        Category updated = categoryRepository.save(category);
        return mapToResponse(updated);
    }

    public CategoryResponse activate(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + id));
        category.setActive(true);
        Category updated = categoryRepository.save(category);
        return mapToResponse(updated);
    }

    public void delete(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new EntityNotFoundException("Category not found with id: " + id);
        }
        categoryRepository.deleteById(id);
    }

    private CategoryResponse mapToResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .sortOrder(category.getSortOrder())
                .active(category.getActive())
                .build();
    }
}
