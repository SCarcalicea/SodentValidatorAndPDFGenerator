package ro.sodent.utils;

import ro.sodent.data.model.PdfProduct;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ProductGroupingUtil {

    public static Map<String, List<PdfProduct>> moveProductsIntoGroups(List<PdfProduct> products) {
        Map<String, List<PdfProduct>> groupedProducts = new HashMap<>();

        List<String> consecutiveIntegers = IntStream.rangeClosed(1, 99)
                .boxed()
                .map(Object::toString)
                .collect(Collectors.toList());

        for(String group : consecutiveIntegers) {
            groupedProducts.putAll(products.stream()
                    .filter(prod -> prod.getProductDescLine1().startsWith("Grup" + group))
                    .collect(Collectors.groupingBy(prod -> prod.getProductDescLine1().substring(4, 5))));
        }

        List<PdfProduct> productsFromGroups = groupedProducts.values().stream()
                .flatMap(Collection::stream)
                .peek(product -> product.setProductDescLine1(product.getProductDescLine1().substring(6)))
                .collect(Collectors.toList());

        for(PdfProduct product : productsFromGroups) {
            products.remove(product);
        }
        return groupedProducts;
    }

}
