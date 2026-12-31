
package com.student.shop.product;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@RestController
@Validated
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "name", "price", "quantity");

    public ProductController(ProductService service) {
        this.service = service;
    }

    // CREATE PRODUCT
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product add(@Valid @RequestBody ProductRequest request) {
        return service.create(request);
    }

    // GET PRODUCTS WITH PAGINATION AND SORTING
    @GetMapping
    public Page<Product> list(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "5") @Min(1) int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sort field");
        }

        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {
            throw new IllegalArgumentException(
                    "Direction must be asc or desc");
        }

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        return service.getPage(PageRequest.of(page, size, sort));
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public Product find(@PathVariable Long id) {
        return service.getOne(id);
    }

    // UPDATE PRODUCT
    @PutMapping("/{id}")
    public Product edit(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {

        return service.update(id, request);
    }

    // DELETE PRODUCT
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.remove(id);
    }

    // SEARCH PRODUCT BY NAME
    @GetMapping("/search")
    public List<Product> search(@RequestParam String name) {
        return service.search(name);
    }

    // FIND PRODUCTS BY CATEGORY
    @GetMapping("/category/{categoryId}")
    public List<Product> findByCategory(
            @PathVariable Long categoryId) {

        return service.findByCategory(categoryId);
    }

    // FIND PRODUCTS BY PRICE RANGE
    @GetMapping("/price-range")
    public List<Product> findByPriceRange(

            @RequestParam("minPrice") @NotNull @DecimalMin("0.01") BigDecimal minPrice,

            @RequestParam("maxPrice") @NotNull @DecimalMin("0.01") BigDecimal maxPrice) {

        if (minPrice.compareTo(maxPrice) > 0) {
            throw new IllegalArgumentException(
                    "Minimum price cannot exceed maximum price");
        }

        return service.findByPriceRange(minPrice, maxPrice);
    }
}
