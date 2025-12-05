package havulala.demo.repository;

import havulala.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findTop10ByOrderBySoldQuantityDesc();

    List<Product> findTop10ByCreatedAtAfterOrderByCreatedAtDesc(LocalDateTime dateTime);
}
