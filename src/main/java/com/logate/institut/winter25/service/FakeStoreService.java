package com.logate.institut.winter25.service;

import com.logate.institut.winter25.enitity.FakeStoreProduct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import java.util.List;

@Service
@RequiredArgsConstructor
public class FakeStoreService {

    private final RestTemplate client;

    @Value("${fakestore.url}/products")
    private String url;

    public List<FakeStoreProduct> getAllProduct() {
        ParameterizedTypeReference<List<FakeStoreProduct>> list =
                new ParameterizedTypeReference<List<FakeStoreProduct>>() {};
        ResponseEntity<List<FakeStoreProduct>> response = client.exchange(url, HttpMethod.GET,null, list);
        return response.getBody();
    }

    public FakeStoreProduct getProductById(Integer id) {
        String url1 = url+"/"+id;
        ResponseEntity<FakeStoreProduct> response = client.exchange(url1, HttpMethod.GET, null, FakeStoreProduct.class);
        return response.getBody();
    }

    public FakeStoreProduct createProduct(FakeStoreProduct fakeStoreProduct) {
//        HttpHeaders httpHeaders = new HttpHeaders();
        HttpEntity<FakeStoreProduct> requestBody = new HttpEntity<>(fakeStoreProduct);
        ResponseEntity<FakeStoreProduct> response = client.exchange(url, HttpMethod.POST, requestBody, FakeStoreProduct.class);
        return response.getBody();
    }
}
