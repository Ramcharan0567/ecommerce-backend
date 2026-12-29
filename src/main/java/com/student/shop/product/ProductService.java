package com.student.shop.product;

import com.student.shop.shared.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(ProductRequest request) {
        Product product = new Product(
                request.name(), request.description(), request.price(),
                request.category(), request.imageUrl(), request.quantity()
        );
        return repository.save(product);
    }

    @Transactional(readOnly = true)
    public Page<Product> getPage(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Product getOne(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", id));
    }

    public Product update(Long id, ProductRequest request) {
        Product current = getOne(id);
        current.revise(
                request.name(), request.description(), request.price(),
                request.category(), request.imageUrl(), request.quantity()
        );
        return repository.save(current);
    }

    public void remove(Long id) {
        Product current = getOne(id);
        repository.delete(current);
    }

    @Transactional(readOnly = true)
    public List<Product> search(String term) {
        return repository.findByNameContainingIgnoreCase(term);
    }
}
