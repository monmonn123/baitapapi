package havulala.demo.service;

import havulala.demo.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> getProductsByCategory(Long categoryId);

    List<Product> getTop10BestSelling();

    List<Product> getTop10Recent();
}