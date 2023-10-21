package ro.sodent.constants;

import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.awt.*;

public class PdfConstants {

    // PRINT CONSTANTS
    public static final float BLEED_SIZE = 2;

    // SODENT PARTICULAR CONSTANTS
    public static final String MAI_MULTE_DETALII = "Pentru mai multe detalii, accesati website.";
    public static final String LEI = "lei";
    public static final String SODENT = "sodent";
    public static final String LOGO_PATH = "/base_images/logo_alb.png";

    public static final String PLUS_IMAGE_PATH = "/base_images/plus.png";
    public static final Color SODENT_BLUE = new Color(84, 182, 217);
    public static final Color SODENT_GREEN = new Color(2, 165, 160);

    // BRAND IMAGE CONSTANTS
    // Image sizes based on brand image of 449 x 160
    public static final float BRAND_HEIGHT_SMALL = 16f;
    public static final float BRAND_WIDTH_SMALL = 39f;
    public static final float BRAND_HEIGHT_MEDIUM = 32f;
    public static final float BRAND_WIDTH_MEDIUM = 89f;
    public static final float BRAND_HEIGHT_BIG = 48f;
    public static final float BRAND_WIDTH_BIG = 134.7f;

    public static final int BRAND_IMAGES_PER_PAGE = 50;
    public static final int BRANDS_PAGE_IMAGE_HEIGHT = 32;
    public static final int BRANDS_PAGE_IMAGE_WIDTH = 89;

    // PRODUCT IMAGE CONSTANTS
    // Image sizes based on product image of 550 x 550
    public static final float CENTERED_IMAGE_SMALL = 95;
    public static final float CENTERED_IMAGE_MEDIUM = 140;
    public static final float CENTERED_IMAGE_BIG = 200;
    public static final int LOGO_WIDTH = 22;  // LOGO SIZE
    public static final int LOGO_HEIGHT = 22; // LOGO SIZE

    public static final int HEADER_FOOTER_HEIGHT = 35;
    public static final float TOOTH_COMPENSATION_Y = 3f;  // LOGO SIZE
    public static final int TOOTH_WIDTH = 29;  // LOGO SIZE
    public static final int TOOTH_HEIGHT = 29; // LOGO SIZE

    public static final int PLUS_WIDTH = 15;  // PLUS SIGN IMAGE
    public static final int PLUS_HEIGHT = 30; // PLUS SIGN IMAGE

    // SPACING CONSTANTS
    public static final int VERTICAL_BOX_SPACING = 18;
    public static final int HORIZONTAL_BOX_SPACING = 9;
    public static final int BOX_MAGIN = 3;
    public static final int EDGE_SPACING = 30; // 1 cm
    public static final int TEXT_SPACING_10 = 10;
    public static final int TEXT_SPACING_5 = 5;
    public static final int TEXT_SPACING_2 = 2;

    // TEXT PROPERTIES
    public static final float STRIKETHROUGH_WIDTH = 0.3f;
    public static final PDType1Font PAGE_FONT_HELVETICA_BOLD = PDType1Font.HELVETICA_BOLD;
    public static final PDType1Font PAGE_FONT_HELVETICA = PDType1Font.HELVETICA_OBLIQUE;

    // FONT SIZE PROPERTIES
    public static final float FONT_4 = 4f;
    public static final float FONT_5 = 5f;
    public static final float FONT_6 = 6f;
    public static final float FONT_7_5 = 7.5f;
    public static final float FONT_8 = 8f;
    public static final float FONT_9 = 9f;
    public static final float FONT_10 = 10f;
    public static final float FONT_12 = 12f;
    public static final float FONT_14 = 14f;
    public static final float FONT_15 = 15f;
    public static final float FONT_16 = 16f;
    public static final float FONT_18 = 18f;
    public static final float FONT_20 = 20f;
    public static final float FONT_22 = 22f;
    public static final float FONT_24 = 24f;
}