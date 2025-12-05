package havulala.demo.service.impl;

import havulala.demo.entity.Product;
import havulala.demo.repository.ProductRepository;
import havulala.demo.service.ProductService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    @Override
    public List<Product> getTop10BestSelling() {
        return productRepository.findTop10ByOrderBySoldQuantityDesc();
    }

    @Override
    public List<Product> getTop10Recent() {
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);
        return productRepository.findTop10ByCreatedAtAfterOrderByCreatedAtDesc(sevenDaysAgo);
    }
}
