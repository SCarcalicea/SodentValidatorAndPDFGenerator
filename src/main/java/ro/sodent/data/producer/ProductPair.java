package ro.sodent.data.producer;

import lombok.Builder;
import ro.sodent.data.model.PdfProduct;

@Builder
public class ProductPair {
    public final PdfProduct leftProduct;
    public final PdfProduct rightProduct;
}