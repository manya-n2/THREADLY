package online.threadly.product.controller;

import online.threadly.product.dao.Response;
import online.threadly.product.model.Product;
import online.threadly.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    @Autowired//asks spring for the object of the class
    private ProductService productService;
    //This needs to be converted into admin api
    @PostMapping("/admin/products")
    public ResponseEntity<Response>createProduct(@RequestBody Product product){ //@Request body is used to tell sb to use product as request body
        var createdProduct=productService.createProduct(product);
        if(createdProduct==null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Response("Product not found",null));
        else
            return ResponseEntity.ok(new Response("Product fetched successfully",createdProduct));


    }
    @GetMapping("/products")
    public ResponseEntity<Response>getProducts(){
        var products=productService.getProducts();
        if(products.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Product not found",null));
        }
        return ResponseEntity.ok(new Response("Product created successfully",products));
    }
   @GetMapping("products/id/{id}")
    public ResponseEntity<Response>getProduct(@PathVariable UUID id){
        Product product=productService.getProduct(id);
        if(product==null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Product not found",null));
        else
          return ResponseEntity.ok(new Response("Product fetched successfully",product));

   }
    @GetMapping("products/slug/{slug}")
    public ResponseEntity<Response> getProductBySlug(@PathVariable String slug){
        Product product=productService.getProductBySlug(slug);
        if(product==null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Product not found",null));
        else
            return ResponseEntity.ok(new Response("Product fetched successfully",product));
    }

    @GetMapping("products/brand/{brand}")
    public ResponseEntity<Response> findAllByBrand(@PathVariable String brand) {
       var product=productService.findAllByBrand(brand);
       if(product==null)
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Product not found",null));
       else
           return ResponseEntity.ok(new Response("Product fetched successfully",product));


    }
    @PutMapping("admin/products/id/{id}")
    public ResponseEntity<Response> updateProduct(@PathVariable UUID id,@RequestBody Product product) {
       var updated=productService.updateProduct(id,product);
       if(updated==null)
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Product not found",null));
       else
           return ResponseEntity.ok(new Response("Product updated successfully",updated));

    }
    @DeleteMapping("admin/products/{id}")
    public ResponseEntity<Response> deleteProduct(@PathVariable UUID id){
        boolean delete= productService.deleteProduct(id);
        if(!delete)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Response("Product not found",null));
        else
            return ResponseEntity.ok(new Response("Product with ID " + id + " deleted successfully",null));
    }


}
