package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.data.DataProducer;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;
import ro.sodent.utils.TextUtils;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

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
    private PdfProduct product;
    private final DataProducer producer;

    private static final int namingLineLength = 30;
    private static final int descriptionLineLength = 40;


    public OneThirdRowBox(PDDocument document, PDPageContentStream content, DataProducer producer) {
        this.content = content;
        this.document = document;
        this.product = producer.retrieveProduct().orElse(null);
        this.producer = producer;
    }

    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        if (product == null) {
            System.out.println("Nu mai sunt produse pentru generarea continutului");
            return;
        }

        System.out.println("Se proceseaza produsul: " + product.getProductLink());

        // Generate content for the top line
        topRightContent(content, product.getDiscountPercentage(), x, y, width, height, FONT_12, BOX_MAGIN); // OK
        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height); // OK

        // Generate content for the image (70 x 70)
        centeredImage(document, content, product.getImagePath(), x, y, width, height, true, false); // OK

        float offsetY = y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD);

        List<String> namingLines = TextUtils.splitString(product.getProductNameLine1(), namingLineLength);
        List<String> descriptionLines = TextUtils.splitString(product.getProductDescLine1(), descriptionLineLength);

        // Generate content for the product name
        centeredNaming(content, Arrays.asList(namingLines.get(0), namingLines.get(1)), x, offsetY, width, FONT_10, PAGE_FONT_HELVETICA); // OK

        // Generate content for the product description
        centeredDescription(content, Arrays.asList(descriptionLines.get(0), descriptionLines.get(1)), x, offsetY, width, FONT_8); // OK

        // STRIKETHROUGH PRICE
        bottomLeftContent(content, product.getStrikeThroughPrice(), x, y, FONT_9); // OK

        // STRIKETHROUGH LEI
        float leftSuffix_X = x + PDFUtils.getTextWidth(product.getStrikeThroughPrice(), PAGE_FONT_HELVETICA_BOLD, FONT_9) + TEXT_SPACING_2;
        bottomLeftContent(content, LEI, leftSuffix_X, y + PDFUtils.textHeight(FONT_9, PAGE_FONT_HELVETICA) / 3, FONT_5);

        // PRICE
        bottomRightContent(content, product.getFullPrice(), x - TEXT_SPACING_10, y, width, FONT_15, SODENT_GREEN); // OK

        // LEI
        bottomRightContent(content, LEI, x, y + PDFUtils.textHeight(FONT_15, PAGE_FONT_HELVETICA_BOLD) / 3, width, FONT_8, SODENT_GREEN);

    }

    @Override
    public void requestNewProduct() {
        product = producer.retrieveProduct().orElse(null);
    }
}