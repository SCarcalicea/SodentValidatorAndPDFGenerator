package ro.sodent.constants;

/**
 * The order of saving the pages is determined from here
 */
public enum PageType {
    COVERS, // Cover pages
    BRANDS, // Pages with brand images
    PAGINA_D, // 2 products per page
    PAGINA_C, // 3 products per page
    PAGINA_E, // 8 boxes/12 products per page
    PAGINA_B, // 10 products per page
    PAGINA_A, // 12 products per page
    PAGINA_F; // 10 complex products per page
}
