
package com.student.shop.product;

import com.student.shop.category.Category;
import com.student.shop.category.CategoryRepository;
import com.student.shop.shared.ResourceNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;

    public ProductService(
            ProductRepository repository,
            CategoryRepository categoryRepository) {

        this.repository = repository;
        this.categoryRepository = categoryRepository;
    }

    // CREATE PRODUCT
    public Product create(ProductRequest request) {

        Category category = getCategory(request.categoryId());

        Product product = new Product(
                request.name(),
                request.description(),
                request.price(),
                category,
                request.imageUrl(),
                request.quantity());

        return repository.save(product);
    }

    // GET ALL PRODUCTS WITH PAGINATION
    @Transactional(readOnly = true)
    public Page<Product> getPage(Pageable pageable) {

        return repository.findAll(pageable);
    }

    // GET PRODUCT BY ID
    @Transactional(readOnly = true)
    public Product getOne(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", id));
    }

    // UPDATE PRODUCT
    public Product update(Long id, ProductRequest request) {

        Product current = getOne(id);

        Category category = getCategory(request.categoryId());

        current.revise(
                request.name(),
                request.description(),
                request.price(),
                category,
                request.imageUrl(),
                request.quantity());

        return repository.save(current);
    }

    // DELETE PRODUCT
    public void remove(Long id) {

        Product current = getOne(id);

        repository.delete(current);
    }

    // SEARCH PRODUCT BY NAME
    @Transactional(readOnly = true)
    public List<Product> search(String term) {

        return repository.findByNameContainingIgnoreCase(term);
    }

    // FIND PRODUCTS BY CATEGORY ID
    @Transactional(readOnly = true)
    public List<Product> findByCategory(Long categoryId) {

        getCategory(categoryId);

        return repository.findByCategory_Id(categoryId);
    }

    // FIND PRODUCTS BY PRICE RANGE
    @Transactional(readOnly = true)
    public List<Product> findByPriceRange(
            BigDecimal minPrice,
            BigDecimal maxPrice) {

        return repository.findByPriceBetween(minPrice, maxPrice);
    }

    // FIND CATEGORY
    private Category getCategory(Long categoryId) {

        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", categoryId));
    }
}
