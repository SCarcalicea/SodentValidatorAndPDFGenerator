package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;
import java.util.Arrays;

import static ro.sodent.constants.PdfConstants.*;

/**
 * This is meant to display pairs of products
 * This content generator is meant to generate content for a box that take 2/3 of the width from the content of the page
 * Top left: brand
 * Top center: brand
 * Top right: discount
 * Left Center: image of product 1
 * Center: plus image
 * Right Center: image of product 2
 * Left center under the image: 4 rows of text (2 for naming and 2 for description for product 1)
 * Right center under the image: 4 rows of text (2 for naming and 2 for description for product 1)
 * Bottom left: price
 * Bottom right: discounted price
 *
 */
public class TwoThirdRowBox extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private final PdfProduct product;

    public TwoThirdRowBox(PDDocument document, PDPageContentStream content, PdfProduct product) {
        this.content = content;
        this.document = document;
        this.product = product;
    }

    public void generateContentBox(float x, float y, float width, float height) throws IOException {

        // Generate content for the top line
        topRightContent(content, product.getDiscountPercentage(), x, y, width, height, FONT_12); // OK
        topLeftImageContent(document, content, product.getBrandImagePath(), x + width / 2 - BRAND_HEIGHT_SMALL, y, height); // OK
        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height); // OK

        // Generate content for the image (70 x 70) PRODUCT 1
        centeredImage(document, content, product.getImagePath(), x, y, width / 2, height, true, false); // OK

        // Generate content for the image (70 x 70) PRODUCT 2
        centeredImage(document, content, product.getImagePath(), x + width / 2, y, width / 2, height, true, false); // OK

        // Plus sign in between the products
        centeredImage(document, content, "plus.png", x, y, width, height, true, true); // OK

        float offsetY = y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD);
        // Generate content for the product name (PRODUCT 1)
        centeredNaming(content, Arrays.asList(product.getProductNameLine1(), product.getProductNameLine2()), x, offsetY, width / 2, FONT_8, PAGE_FONT_HELVETICA_BOLD); // OK

        // Generate content for the product name (PRODUCT 2)
        centeredNaming(content, Arrays.asList(product.getProductNameLine1(), product.getProductNameLine2()), x + width / 2, offsetY, width / 2, FONT_8, PAGE_FONT_HELVETICA_BOLD); // OK

        // Generate content for the product description (PRODUCT 1)
        centeredDescription(content, Arrays.asList(product.getProductDescLine1(), product.getProductDescLine2()), x, offsetY, width / 2, FONT_6); // OK

        // Generate content for the product description (PRODUCT 2)
        centeredDescription(content, Arrays.asList(product.getProductDescLine1(), product.getProductDescLine2()), x + width / 2, offsetY, width / 2, FONT_6); // OK

        // Generate content for the bottom line
        float fullPriceX = x + width / 2 - PDFUtils.getTextWidth(product.getStrikeThroughPrice(), PAGE_FONT_HELVETICA, FONT_10) - TEXT_SPACING_5;
        bottomLeftContent(content, product.getStrikeThroughPrice(), fullPriceX, y, FONT_10); // OK

        float discountedPriceX = x - width / 2 + PDFUtils.getTextWidth(product.getFullPrice(), PAGE_FONT_HELVETICA_BOLD, FONT_10) + TEXT_SPACING_10 + TEXT_SPACING_5;
        bottomRightContent(content, product.getFullPrice(), discountedPriceX, y, width, FONT_10, SODENT_GREEN); // OK

    }
}