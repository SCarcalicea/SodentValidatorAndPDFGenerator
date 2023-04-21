package ro.sodent.datamodel;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class PdfProduct {
    private String discountedItems = " ";
    private String discountPercentage = " ";
    private String imagePath = " ";
    private String productNameLine1 = " ";
    private String productNameLine2 = " ";
    private String strikeThroughPrice = " ";
    private String fullPrice = " ";
    private String productLink = "www.sodent.ro";
}