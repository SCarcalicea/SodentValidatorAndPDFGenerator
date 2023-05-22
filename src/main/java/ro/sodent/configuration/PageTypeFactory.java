package ro.sodent.configuration;

import ro.sodent.constants.PageType;
import ro.sodent.generator.*;

import java.util.HashMap;
import java.util.Map;

public class PageTypeFactory {

    private final Map<PageType, GenericPageGenerator> pageTypeMapper = new HashMap<>();

    public PageTypeFactory() {
        pageTypeMapper.put(PageType.PAGINA_A, new TwelveProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_B, new TenProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_C, new ThreeProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_D, new TwoProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_E, new EightProductsPageGenerator());
    }

    public GenericPageGenerator getContentType(PageType type) {
        return pageTypeMapper.get(type);
    }
}