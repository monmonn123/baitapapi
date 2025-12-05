package havulala.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import havulala.demo.entity.Product;
import havulala.demo.service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/top-selling")
    public List<Product> getTopSellingProducts() {
        return productService.getTop10BestSelling();
    }

    @GetMapping("/recent")
    public List<Product> getRecentProducts() {
        return productService.getTop10Recent();
    }
}