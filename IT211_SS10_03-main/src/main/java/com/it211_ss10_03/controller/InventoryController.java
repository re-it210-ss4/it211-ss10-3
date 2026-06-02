package com.it211_ss10_03.controller;

import com.it211_ss10_03.model.dto.InventoryRequest;
import com.it211_ss10_03.model.dto.ProductDto;
import com.it211_ss10_03.model.entity.Product;
import com.it211_ss10_03.responsitory.ProductRepository;
import com.it211_ss10_03.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class InventoryController {

    @Autowired private ProductRepository productRepository;
    @Autowired private InventoryService inventoryService;

    @PostMapping("/products")
    public ResponseEntity<?> createProduct(@RequestBody ProductDto dto) {
        log.info("[API POST] Nhận yêu cầu tạo sản phẩm mới. SKU: {}", dto.getSku());

        Product p = new Product();
        p.setName(dto.getName());
        p.setQuantity(dto.getQuantity());
        p.setSku(dto.getSku());

        Product savedProduct = productRepository.save(p);
        log.info("[API POST] Tạo sản phẩm thành công. ID sản phẩm: {}", savedProduct.getId());
        return ResponseEntity.ok(savedProduct);
    }

    @PostMapping("/inventory/import")
    public ResponseEntity<?> importStock(@RequestBody InventoryRequest req) {
        log.info("[API POST] Nhận yêu cầu NHẬP KHO. SKU: {}, Số lượng: {}, Người thực hiện ID: {}",
                req.getSku(), req.getQuantity(), req.getKeeperId());

        inventoryService.importWarehouse(req.getSku(), req.getQuantity(), req.getKeeperId());

        log.info("[API POST] Xử lý yêu cầu nhập kho thành công cho SKU: {}", req.getSku());
        return ResponseEntity.ok("Nhập kho thành công");
    }

    @PostMapping("/inventory/export")
    public ResponseEntity<?> exportStock(@RequestBody InventoryRequest req) {
        log.info("[API POST] Nhận yêu cầu XUẤT KHO. SKU: {}, Số lượng: {}, Người thực hiện ID: {}",
                req.getSku(), req.getQuantity(), req.getKeeperId());

        inventoryService.exportWarehouse(req.getSku(), req.getQuantity(), req.getKeeperId());

        log.info("[API POST] Xử lý yêu cầu xuất kho thành công cho SKU: {}", req.getSku());
        return ResponseEntity.ok("Xuất kho thành công");
    }

    @GetMapping("/inventory/low-stock")
    public ResponseEntity<List<Product>> getLowStock() {
        log.info("[API GET] Nhận yêu cầu lấy danh sách sản phẩm sắp hết hàng (< 5)");

        List<Product> lowStockProducts = inventoryService.getLowStockProducts();

        log.info("[API GET] Tìm thấy {} sản phẩm sắp hết hàng", lowStockProducts.size());
        return ResponseEntity.ok(lowStockProducts);
    }
}
