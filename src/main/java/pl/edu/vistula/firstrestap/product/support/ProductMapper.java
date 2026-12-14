
package pl.edu.vistula.firstrestap.product.support;
import pl.edu.vistula.firstrestap.product.api.request.UpdateProductRequest;
import org.springframework.stereotype.Component;
import pl.edu.vistula.firstrestap.product.api.request.ProductRequest;
import pl.edu.vistula.firstrestap.product.api.response.ProductResponse;
import pl.edu.vistula.firstrestap.product.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        return product;
    }

    public ProductResponse toItemResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        return response;
    }
    public Product toProduct(Long id, UpdateProductRequest request) {
        Product product = new Product();
        product.setId(id);
        product.setName(request.getName());
        return product;
    }
}
