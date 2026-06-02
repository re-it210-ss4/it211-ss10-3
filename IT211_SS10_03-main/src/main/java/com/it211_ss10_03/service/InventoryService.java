package com.it211_ss10_03.service;

import com.it211_ss10_03.model.entity.Product;
import com.it211_ss10_03.responsitory.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public void importWarehouse(String sku, Long quantity, Long keeperId) {
        productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU: " + sku));

        productRepository.importProduct(sku, quantity);
    }

    @Transactional
    public void exportWarehouse(String sku, Long quantity, Long keeperId) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU: " + sku));

        if (product.getQuantity() < quantity) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại");
        }

        productRepository.exportProduct(sku, quantity);
    }

    public List<Product> getLowStockProducts() {
        return productRepository.findByQuantityLessThan(5L);
    }
}
