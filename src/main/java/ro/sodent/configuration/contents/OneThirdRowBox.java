package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.IOException;
import java.util.Arrays;

import static ro.sodent.constants.PdfConstants.*;

/**
 *
 * This content generator is meant to generate content for a box that take 1/3 of the width from the content of the page
 * Top left: brand
 * Top right: discount
 * Center: image of product
 * Center under the image: 4 rows of text (2 for naming and 2 for description)
 * Bottom left: price
 * Bottom right: discounted price
 *
 */
public class OneThirdRowBox extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private final PdfProduct product;

    public OneThirdRowBox(PDDocument document, PDPageContentStream content, PdfProduct product) {
        this.content = content;
        this.document = document;
        this.product = product;
    }

    public void generateContentBox(float x, float y, float width, float height) throws IOException {

        // Generate content for the top line
        topRightContent(content, product.getDiscountPercentage(), x, y, width, height, FONT_12); // OK
        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height); // OK

        // Generate content for the image (70 x 70)
        centeredImage(document, content, product.getImagePath(), x, y, width, height, true); // OK

        float offsetY = y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD);
        // Generate content for the product name
        centeredNaming(content, Arrays.asList(product.getProductNameLine1(), product.getProductNameLine2()), x, offsetY, width, FONT_8, PAGE_FONT_HELVETICA_BOLD); // OK

        // Generate content for the product description
        centeredDescription(content, Arrays.asList(product.getProductDescLine1(), product.getProductDescLine2()), x, offsetY, width, FONT_6); // OK

        // Generate content for the bottom line
        bottomLeftContent(content, product.getStrikeThroughPrice(), x, y, FONT_10); // OK
        bottomRightContent(content, product.getFullPrice(), x, y, width, FONT_10, SODENT_GREEN); // OK

    }
}