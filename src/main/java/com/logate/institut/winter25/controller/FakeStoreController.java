package com.logate.institut.winter25.controller;

import com.logate.institut.winter25.enitity.FakeStoreProduct;
import com.logate.institut.winter25.service.FakeStoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/fake-store")
@RequiredArgsConstructor
public class FakeStoreController {

    private final FakeStoreService fakeStoreService;

    @GetMapping("products")
    public ResponseEntity<List<FakeStoreProduct>> getAllProduct() {
        List<FakeStoreProduct> response = fakeStoreService.getAllProduct();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("products/{id}")
    public ResponseEntity<FakeStoreProduct> getProductById(@PathVariable Integer id) {
        FakeStoreProduct response = fakeStoreService.getProductById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("products")
    public ResponseEntity<FakeStoreProduct> createProduct(@RequestBody FakeStoreProduct fakeStoreProduct) {
        FakeStoreProduct response = fakeStoreService.createProduct(fakeStoreProduct);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}


