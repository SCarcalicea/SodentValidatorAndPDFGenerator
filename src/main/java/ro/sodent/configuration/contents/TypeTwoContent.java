package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.constants.PdfConstants;
import ro.sodent.datamodel.PdfProduct;

import java.io.IOException;
import java.util.Arrays;

/**
 *
 * This content generator is meant to generate content for a box that take half(1/2) of the width from the content of the page
 * Top left: brand
 * Top right: discount
 * Center-left: image of product
 * Center right: 4 rows of text (2 for naming and 2 for description)
 * Bottom left: price
 * Bottom right: discounted price
 *
 */
public class TypeTwoContent extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private final PdfProduct product;

    public TypeTwoContent(PDDocument document, PDPageContentStream content, PdfProduct product) {
        this.content = content;
        this.document = document;
        this.product = product;
    }

    @Override
    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height);
        topRightContent(content, product.getDiscountPercentage(), x, y, width, height);

        // Insert the image in the left half of the box and center it
        centeredImage(document, content, product.getImagePath(), x, y, width / 2, height, false);

        // Insert naming and description if the right half of the box and center it
        leftCenteredDescription(content, Arrays.asList(product.getProductNameLine1(), product.getProductDescLine2()), x, y, width, height, PdfConstants.FONT_6);
        leftCenteredNaming(content, Arrays.asList(product.getProductDescLine1(), product.getProductNameLine2()), x, y, width, height);

        // Centering the prices can be done by altering x from bottomLeftContent() and width from bottomRightContent()
        bottomLeftContent(content, product.getStrikeThroughPrice(), x, y);
        bottomRightContent(content, product.getFullPrice(), x, y, width);
    }
}
