package online.threadly.product.service;

import jakarta.transaction.Transactional;
import online.threadly.product.model.Product;
import online.threadly.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService implements serviceinterface {
    @Autowired
    private ProductRepository productRepository;
    public Product createProduct(Product product){

        return productRepository.save(product);
    }
    public List<Product> getProducts(){
    return productRepository.findAll();
    }
    public Product getProduct(UUID id){
//        Optional<Product> product= productRepository.findById(id);//findById may return a null therefore use optional
//        if(product.isPresent()){
//            return product.get();
//        }
//        else return null;
        return productRepository.findById(id).orElse(null);//functional programming
    }
    public Product getProductBySlug(String slug){
        return productRepository.findBySlug(slug).orElse(null);
    }
    public List<Product> findAllByBrand(String brand){
        return productRepository.findAllByBrand(brand);
    }
   @Transactional
    public Product updateProduct(UUID id, Product product) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    System.out.println("Updating product: " + existingProduct.getId() +
                            " | Old name: " + existingProduct.getName() +
                            " | New name: " + product.getName());
                    existingProduct.setName(product.getName());
                    existingProduct.setPrice(product.getPrice());
                    existingProduct.setDescription(product.getDescription());
                    existingProduct.setSlug(product.getSlug());
                    existingProduct.setImages(product.getImages());
                    existingProduct.setBrand(product.getBrand());
                    existingProduct.setStock(product.getStock());
                    existingProduct.setRating(product.getRating());
                    existingProduct.setRatingCount(product.getRatingCount());
                    existingProduct.setIsFeatured(product.getIsFeatured());

                    return productRepository.save(existingProduct);

                })
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }

    @Override
    public boolean deleteProduct(UUID id) {
      Optional<Product> product=productRepository.findById(id);
      if(product.isPresent()){
          productRepository.deleteById(id);
          return true;
      }
      else {
          return false;
      }


    }}

