package com.it211_ss10_03.responsitory;
import com.it211_ss10_03.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    // Lọc sản phẩm sắp hết hàng (quantity < 5)
    List<Product> findByQuantityLessThan(Long quantity);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :qty WHERE p.sku = :sku")
    int importProduct(@Param("sku") String sku, @Param("qty") Long qty);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :qty WHERE p.sku = :sku AND p.quantity >= :qty")
    int exportProduct(@Param("sku") String sku, @Param("qty") Long qty);
}
