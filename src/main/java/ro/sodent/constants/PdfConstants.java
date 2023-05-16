package ro.sodent.constants;

import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDTrueTypeFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.awt.*;

public class PdfConstants {
    public static final String SODENT = "sodent";
    public static final String LOGO_PATH = "logo_alb.png";
    public static final Color SODENT_BLUE = new Color(84, 182, 217);
    public static final Color SODENT_GREEN = new Color(2, 165, 160);
    public static final int IMAGE_WIDTH = 30;
    public static final int IMAGE_HEIGHT = 30;
    public static final int VERTICAL_BOX_SPACING = 18;
    public static final int HORIZONTAL_BOX_SPACING = 9;
    public static final int TEXT_SPACING_10 = 10;
    public static final int TEXT_SPACING_5 = 5;
    public static final float STRIKETHROUGH_WIDTH = 0.3f;
    public static final int BOX_MAGIN = 3;
    public static final int EDGE_SPACING = 30; // 1 cm
    public static final float FONT_6 = 6f;
    public static final float FONT_8 = 8f;
    public static final float FONT_10 = 10f;
    public static final float FONT_12 = 12f;
    public static final float FONT_14 = 14f;
    public static final float FONT_16 = 16f;
    public static final float FONT_18 = 18f;
    public static final float FONT_20 = 20f;
    public static final PDType1Font PAGE_FONT_HELVETICA_BOLD = PDType1Font.HELVETICA_BOLD;
    public static final PDType1Font PAGE_FONT_HELVETICA = PDType1Font.HELVETICA_OBLIQUE;
}