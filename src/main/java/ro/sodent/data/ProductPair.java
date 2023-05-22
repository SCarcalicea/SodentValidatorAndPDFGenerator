package ro.sodent.data;

import lombok.Builder;
import ro.sodent.datamodel.PdfProduct;

@Builder
public class ProductPair {
    public final PdfProduct leftProduct;
    public final PdfProduct rightProduct;
}