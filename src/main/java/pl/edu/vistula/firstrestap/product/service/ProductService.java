package pl.edu.vistula.firstrestap.product.service;

import org.springframework.stereotype.Service;
import pl.edu.vistula.firstrestap.product.api.request.ProductRequest;
import pl.edu.vistula.firstrestap.product.api.request.UpdateProductRequest;
import pl.edu.vistula.firstrestap.product.api.response.ProductResponse;
import pl.edu.vistula.firstrestap.product.domain.Product;
import pl.edu.vistula.firstrestap.product.repository.ProductRepository;
import pl.edu.vistula.firstrestap.product.support.ProductMapper;
import pl.edu.vistula.firstrestap.product.support.ProductExceptionSupplier;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository,
                          ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public ProductResponse create(ProductRequest request) {
        Product product = productMapper.toProduct(request);
        Product savedProduct = productRepository.save(product);
        return productMapper.toItemResponse(savedProduct);
    }

    public ProductResponse find(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));

        return productMapper.toItemResponse(product);
    }

    public ProductResponse update(Long id, UpdateProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));

        ProductResponse response = productMapper.toItemResponse(product);

        product.setName(request.getName());
        productRepository.save(product);

        return response;
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toItemResponse)
                .toList();
    }

    public void delete(Long id) {
        productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));

        productRepository.deleteById(id);
    }
}