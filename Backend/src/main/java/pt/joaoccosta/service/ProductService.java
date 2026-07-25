package pt.joaoccosta.service;

import pt.joaoccosta.model.Product;
import pt.joaoccosta.model.Category;
import pt.joaoccosta.dto.ProductRequest;
import pt.joaoccosta.dto.ProductResponse;
import pt.joaoccosta.repositorie.ProductRepository;
import pt.joaoccosta.repositorie.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public ProductResponse create(ProductRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + request.getCategoryId()));

        Product product = Product.builder()
                .category(category)
                .name(request.getName())
                .price(request.getPrice())
                .sortOrder(request.getSortOrder())
                .image(request.getImage())
                .active(true)
                .build();
        Product saved = productRepository.save(product);
        return mapToResponse(saved);
    }

    public List<ProductResponse> list(Integer categoryId, Boolean includeInactive) {
        List<Product> products;

        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + categoryId));

            if (includeInactive != null && includeInactive) {
                products = productRepository.findByCategory(category);
            } else {
                products = productRepository.findByCategoryAndActiveOrderBySortOrder(category, true);
            }
        } else {
            if (includeInactive != null && includeInactive) {
                products = productRepository.findAll();
            } else {
                products = productRepository.findByActiveOrderBySortOrder(true);
            }
        }

        return products.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse getById(Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + id));
        return mapToResponse(product);
    }

    public ProductResponse update(Integer id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + id));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + request.getCategoryId()));

        product.setCategory(category);
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setSortOrder(request.getSortOrder());
        product.setImage(request.getImage());
        Product updated = productRepository.save(product);
        return mapToResponse(updated);
    }

    public ProductResponse deactivate(Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + id));
        product.setActive(false);
        Product updated = productRepository.save(product);
        return mapToResponse(updated);
    }

    public ProductResponse activate(Integer id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + id));
        product.setActive(true);
        Product updated = productRepository.save(product);
        return mapToResponse(updated);
    }

    public void delete(Integer id) {
        if (!productRepository.existsById(id)) {
            throw new EntityNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    public Product getProductOrThrow(Integer productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + productId));
    }

    private ProductResponse mapToResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .categoryId(product.getCategory().getId())
                .name(product.getName())
                .price(product.getPrice())
                .sortOrder(product.getSortOrder())
                .image(product.getImage())
                .active(product.getActive())
                .build();
    }
}
