package ro.sodent.configuration;

import ro.sodent.constants.PageType;

import java.util.HashMap;
import java.util.Map;

public class PageNumbersFactory {

    private final Map<PageType, Integer> numberOfRequiredProductsPerConfiguration = new HashMap<>();

    public PageNumbersFactory() {
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_A, 12);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_B, 10);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_C, 3);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_D, 2);
        numberOfRequiredProductsPerConfiguration.put(PageType.PAGINA_E, 8);
    }

    public int getNumberOfProductsPerConfiguration(PageType type) {
        return numberOfRequiredProductsPerConfiguration.get(type);
    }
}
