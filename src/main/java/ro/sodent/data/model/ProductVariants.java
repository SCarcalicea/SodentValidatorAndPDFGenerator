package ro.sodent.data.model;

import lombok.Builder;

@Builder
public class ProductVariants {
    private String variantNam;
    private String numberOfItems;
    private String ean;
    private String price;
    private String oldPrice;
}