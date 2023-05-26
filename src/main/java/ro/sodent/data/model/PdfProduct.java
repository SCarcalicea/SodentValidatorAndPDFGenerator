package ro.sodent.data.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class PdfProduct {
    private String discountedItems = "";
    private String discountPercentage = "";
    private String imagePath = "";
    private String brandImagePath = "";
    private String productNameLine1 = "";
    private String productNameLine2 = "";
    private String productDescLine1 = "";
    private String productDescLine2 = "";
    private String strikeThroughPrice = "";
    private String fullPrice = "";
    private String productLink = "";
    private String cantitate = "";
    private String pretRedusPerBuc = "";
    private String aiEconomisit = "";
    private List<String> characteristics;
}