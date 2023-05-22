package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.constants.PdfConstants;
import ro.sodent.data.DataProducer;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;
import java.util.Arrays;

import static ro.sodent.constants.PdfConstants.*;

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
public class HalfRowBox extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private PdfProduct product;

    private final DataProducer producer;

    public HalfRowBox(PDDocument document, PDPageContentStream content, DataProducer producer) {
        this.content = content;
        this.document = document;
        this.product = producer.retrieveProduct().orElse(null);
        this.producer = producer;
    }

    @Override
    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        if (product == null) {
            System.out.println("Nu mai sunt produse pentru generarea continutului");
            return;
        }

        System.out.println("Se proceseaza produsul: " + product.getProductLink());

        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height);
        topRightContent(content, product.getDiscountPercentage(), x, y, width, height, FONT_12, BOX_MAGIN);

        // Insert the image in the left half of the box and center it
        centeredImage(document, content, product.getImagePath(), x, y, width / 2, height, false, false);

        float nameDescriptionY = y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA);

        // Insert naming and description if the right half of the box and center it
        leftCenteredDescription(content, Arrays.asList(product.getProductNameLine1(), product.getProductDescLine2()), x, nameDescriptionY, width, height, PdfConstants.FONT_8);
        leftCenteredNaming(content, Arrays.asList(product.getProductDescLine1(), product.getProductNameLine2()), x, nameDescriptionY, width, height);

        // STRIKETHROUGH PRICE
        bottomLeftContent(content, product.getStrikeThroughPrice(), x + width / 8, y, FONT_9);

        // STRIKETHROUGH LEI
        float leftSuffix_X = x + width / 8 + PDFUtils.getTextWidth(product.getStrikeThroughPrice(), PAGE_FONT_HELVETICA_BOLD, FONT_4) + TEXT_SPACING_10 + TEXT_SPACING_5 + TEXT_SPACING_2;
        bottomLeftContent(content, LEI, leftSuffix_X, y + PDFUtils.textHeight(FONT_9, PAGE_FONT_HELVETICA) / 3, FONT_4);

        // PRICE
        bottomRightContent(content, product.getFullPrice(), x - width / 8, y, width, FONT_15, SODENT_GREEN);
        // LEI
        bottomRightContent(content, LEI, x - width / 8 + TEXT_SPACING_10, y + PDFUtils.textHeight(FONT_15, PAGE_FONT_HELVETICA_BOLD) / 3, width, FONT_8, SODENT_GREEN);
    }

    @Override
    public void requestNewProduct() {
        product = producer.retrieveProduct().orElse(null);
    }
}
