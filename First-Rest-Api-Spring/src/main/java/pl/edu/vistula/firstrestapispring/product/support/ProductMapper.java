package pl.edu.vistula.firstrestapispring.product.support;

import org.springframework.stereotype.Component;
import pl.edu.vistula.firstrestapispring.product.api.request.ProductRequest;
import pl.edu.vistula.firstrestapispring.product.api.request.UpdateProductRequest;
import pl.edu.vistula.firstrestapispring.product.api.response.ProductResponse;
import pl.edu.vistula.firstrestapispring.product.domain.Product;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest productRequest){
        return copy(productRequest, new Product());
    }

    public Product toProduct(Product product, UpdateProductRequest updateProductRequest){
        return copy(updateProductRequest, product);
    }

    public ProductResponse toProductResponse(Product product){
        return new ProductResponse(product.getId(), product.getName(), product.getPrice(),
                product.getStock(), product.getCategory());
    }

    private Product copy(ProductRequest request, Product product) {
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock() == null ? 0 : request.getStock());
        product.setCategory(request.getCategory());
        return product;
    }
}
