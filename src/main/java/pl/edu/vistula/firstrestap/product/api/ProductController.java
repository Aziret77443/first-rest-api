
package pl.edu.vistula.firstrestap.product.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.edu.vistula.firstrestap.product.api.request.ProductRequest;
import pl.edu.vistula.firstrestap.product.api.response.ProductResponse;
import pl.edu.vistula.firstrestap.product.service.ProductService;
import pl.edu.vistula.firstrestap.product.api.request.UpdateProductRequest;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(
            @RequestBody ProductRequest request) {

        ProductResponse response = productService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> find(
            @PathVariable Long id) {

        return ResponseEntity.ok(productService.find(id));
    }
    @PutMapping("/{id}")
    public ProductResponse update(
            @PathVariable Long id,
            @RequestBody UpdateProductRequest request) {

        return productService.update(id, request);
    }
    @GetMapping
    public List<ProductResponse> findAll() {
        return productService.findAll();
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
