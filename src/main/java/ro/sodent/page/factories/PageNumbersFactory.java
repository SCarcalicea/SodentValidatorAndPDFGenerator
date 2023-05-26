package ro.sodent.page.factories;

import ro.sodent.constants.PageType;

import java.util.HashMap;
import java.util.Map;

public class PageNumbersFactory {

    // PageType and Integer means that for each page type there is a minimum number of required products
    // For the cover pages and brand pages there are no product requirements, hence the 0 value for both
    private final Map<PageType, Integer> numberOfRequiredProductsPerConfiguration = new HashMap<>();

    public PageNumbersFactory() {
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_A, 12);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_B, 10);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_C, 3);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_D, 2);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_E, 8);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_F, 10);
        numberOfRequiredProductsPerConfiguration.put(PageType.BRANDS, 0);
        numberOfRequiredProductsPerConfiguration.put(PageType.COVERS, 0);
    }

    public int getNumberOfProductsPerConfiguration(PageType type) {
        return numberOfRequiredProductsPerConfiguration.get(type);
    }
}
