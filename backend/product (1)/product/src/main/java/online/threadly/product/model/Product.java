package online.threadly.product.model;

import jakarta.persistence.*;

import lombok.Data;
import org.springframework.context.annotation.Primary;

import java.time.LocalDateTime;
import java.util.UUID;
@Data
@Entity//database ke product name ki table with all these columns
@Table(name="products")
public class Product {//HOW THE PRODUCT WILL LOOK LIKE
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)


    private UUID id;//UNIVERSAL UNIQUE ID
    @Column(nullable = false)//if name not sent then it will give error
    private String name;
    private String slug;
    private String[] images;
    private String brand;
    private String description;
    private Integer stock;
    private Double price;
    private Double rating;
    @Column(name="rating_count")//to give particular column name
    private Integer ratingCount;
    private Boolean isFeatured;
    private LocalDateTime createdAt;


    @PrePersist
    protected void onCreate() {
        this.createdAt=LocalDateTime.now();
    }

    }


