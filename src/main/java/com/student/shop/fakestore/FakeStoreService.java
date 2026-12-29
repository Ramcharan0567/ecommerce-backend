package com.student.shop.fakestore;

import com.student.shop.shared.ExternalServiceException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Arrays;
import java.util.List;

@Service
public class FakeStoreService {
    private final RestClient client;

    public FakeStoreService(RestClient fakeStoreRestClient) {
        this.client = fakeStoreRestClient;
    }

    public List<FakeStoreProduct> fetchProducts() {
        try {
            FakeStoreProduct[] result = client.get()
                    .uri("/products")
                    .retrieve()
                    .body(FakeStoreProduct[].class);
            return result == null ? List.of() : Arrays.asList(result);
        } catch (RestClientException ex) {
            throw new ExternalServiceException("Could not retrieve products from FakeStore API");
        }
    }

    public FakeStoreProduct fetchProduct(Long id) {
        try {
            return client.get()
                    .uri("/products/{id}", id)
                    .retrieve()
                    .body(FakeStoreProduct.class);
        } catch (RestClientException ex) {
            throw new ExternalServiceException("Could not retrieve product " + id + " from FakeStore API");
        }
    }
}
