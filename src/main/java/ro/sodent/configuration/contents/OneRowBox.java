package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;
import java.util.Arrays;

import static ro.sodent.constants.PdfConstants.*;

/**
 * This content generator is meant to generate content for a box that take the entire width from the content of the page
 * Top left: brand
 * Top center: discount
 * Center left: image of product
 * Center right: product name and characteristics
 * Bottom left: price
 * Bottom right: discounted price
 */
public class OneRowBox extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private final PdfProduct product;

    public OneRowBox(PDDocument document, PDPageContentStream content, PdfProduct product) {
        this.content = content;
        this.document = document;
        this.product = product;
    }

    @Override
    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        float textWidth = PDFUtils.getTextWidth("   " + product.getDiscountPercentage() + "   ", PAGE_FONT_HELVETICA_BOLD, FONT_20);

        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height);
        topRightContent(content, product.getDiscountPercentage(), x + textWidth / 2, y, width / 2, height, FONT_18);

        // Insert the image in the left half of the box and center it
        centeredImage(document, content, product.getImagePath(), x, y, width / 2, height, false, false);

        float caracteristicsY = y;
        float scalingFactor = getScalingFactor(document, height);
        if (scalingFactor < 2.5) {
            caracteristicsY += height/3;
        }

        // Insert naming and description if the right half of the box and center it
        leftCenteredCharacteristics(content,
                Arrays.asList(product.getProductNameLine1(), product.getProductNameLine2()),
                Arrays.asList(product.getProductDescLine1(), product.getProductDescLine2(), product.getProductNameLine1(), product.getProductNameLine2()),
                x + width / 2,
                caracteristicsY,
                width,
                height,
                FONT_16,
                PAGE_FONT_HELVETICA_BOLD,
                PAGE_FONT_HELVETICA);

        // STRIKETHROUGH PRICE
        bottomLeftContent(content, product.getStrikeThroughPrice(), x, y, FONT_12);

        // STRIKETHROUGH LEI
        float leftSuffix_X = x + PDFUtils.getTextWidth(product.getStrikeThroughPrice(), PAGE_FONT_HELVETICA_BOLD, FONT_12) + TEXT_SPACING_2;
        bottomLeftContent(content, LEI, leftSuffix_X, y + PDFUtils.textHeight(FONT_12, PAGE_FONT_HELVETICA) / 3, FONT_6);

        // PRICE
        float fullPriceWidth = PDFUtils.getTextWidth(product.getFullPrice(), PAGE_FONT_HELVETICA_BOLD, FONT_20);
        float fullPrice_X = x + fullPriceWidth / 2;
        bottomRightContent(content, product.getFullPrice(), fullPrice_X, y, width / 2, FONT_20, SODENT_GREEN);

        // LEI
        float rightSuffix_X = fullPrice_X + TEXT_SPACING_2 + TEXT_SPACING_10;
        bottomRightContent(content, LEI, rightSuffix_X, y + PDFUtils.textHeight(FONT_20, PAGE_FONT_HELVETICA_BOLD) / 3, width / 2, FONT_10, SODENT_GREEN);
    }
}
