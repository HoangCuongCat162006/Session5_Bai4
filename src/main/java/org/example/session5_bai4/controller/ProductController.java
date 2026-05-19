package org.example.session5_bai4.controller;


import org.example.session5_bai4.controller.*;
import org.example.session5_bai4.repository.ProductRepository;
import jakarta.validation.Valid;
import org.example.session5_bai4.entity.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // Lấy toàn bộ sản phẩm
    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    // Thêm sản phẩm
    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody Product product) {
        Product saved = repository.save(product);
        return ResponseEntity.ok(saved);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<?> updateFull(
            @PathVariable Long id,
            @Valid @RequestBody Product product
    ) {

        // Kiểm tra id có tồn tại không
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        // Giữ nguyên id cũ
        product.setId(id);

        // Lưu cập nhật
        Product updated = repository.save(product);

        return ResponseEntity.ok(updated);
    }


    // PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<?> updatePartial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        Optional<Product> optionalProduct = repository.findById(id);

        // Không tìm thấy product
        if (optionalProduct.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Product product = optionalProduct.get();

        // Cập nhật name nếu có
        if (updates.containsKey("name")) {
            product.setName((String) updates.get("name"));
        }

        // Cập nhật price nếu có
        if (updates.containsKey("price")) {

            Object value = updates.get("price");

            // Ép kiểu sang Double
            Double price = Double.valueOf(value.toString());

            product.setPrice(price);
        }

        Product updated = repository.save(product);

        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        // Kiểm tra tồn tại
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        // Xóa sản phẩm
        repository.deleteById(id);

        // 204 No Content
        return ResponseEntity.noContent().build();
    }
}