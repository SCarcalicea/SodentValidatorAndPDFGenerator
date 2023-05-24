package ro.sodent.data.model;

import lombok.Builder;
import java.util.List;

@Builder
public class Product {
    private String title;
    private String keywords;
    private String description;
    private String brand;
    private String link;
    private String category;
    private List<ProductVariants> variations;
}