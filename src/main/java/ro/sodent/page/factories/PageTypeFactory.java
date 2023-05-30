package ro.sodent.page.factories;

import ro.sodent.constants.PageType;
import ro.sodent.page.generators.*;

import java.util.HashMap;
import java.util.Map;

public class PageTypeFactory {

    private final Map<PageType, GenericPageGenerator> pageTypeMapper = new HashMap<>();

    public PageTypeFactory() {
        pageTypeMapper.put(PageType.PAGINA_E, new TwelveProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_F, new TenProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_B, new ThreeProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_A, new TwoProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_D, new EightProductsPageGenerator());
        pageTypeMapper.put(PageType.PAGINA_C, new TenComplexProductsPageGenerator());
        pageTypeMapper.put(PageType.BRANDS, new BrandsPageGenerator());
        pageTypeMapper.put(PageType.COVERS, new CoverPageGenerator());
    }

    public GenericPageGenerator getContentType(PageType type) {
        return pageTypeMapper.get(type);
    }
}