package com.student.shop.fakestore;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fakestore")
public class FakeStoreController {
    private final FakeStoreService service;

    public FakeStoreController(FakeStoreService service) {
        this.service = service;
    }

    @GetMapping("/products")
    public List<FakeStoreProduct> getExternalProducts() {
        return service.fetchProducts();
    }

    @GetMapping("/products/{id}")
    public FakeStoreProduct getExternalProduct(@PathVariable Long id) {
        return service.fetchProduct(id);
    }
}
