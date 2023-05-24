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
import java.util.stream.Collectors;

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
    private PdfProduct product;
    private final DataProducer producer;

    private static final int namingLineLength = 35;
    private static final int characteristicsLineLength = 55;

    public OneRowBox(PDDocument document, PDPageContentStream content, DataProducer producer) {
        this.content = content;
        this.document = document;
        this.producer = producer;
        this.product = producer.retrieveCharacteristicsProduct().orElse(null);
    }

    @Override
    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        if (product == null) {
            System.out.println("Nu mai sunt produse pentru generarea continutului");
            return;
        }

        System.out.println("Se proceseaza produsul: " + product.getProductLink());

        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height);
        topRightContent(content, product.getDiscountPercentage(), x, y, width / 2, height, FONT_18, TEXT_SPACING_5);

        // Insert the image in the left half of the box and center it
        centeredImage(document, content, product.getImagePath(), x, y, width / 2, height, false, false);

        List<String> namingLines = TextUtils.splitString(product.getProductNameLine1(), namingLineLength);

        List<String> characteristicsList = product.getCharacteristics().stream().map(characteristics -> TextUtils.trimString(characteristics, characteristicsLineLength)).collect(Collectors.toList());

        // Insert naming and description if the right half of the box and center it
        leftCenteredCharacteristics(content,
                Arrays.asList(namingLines.get(0), namingLines.get(1)),
                characteristicsList,
                x + width / 2,
                y,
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
        bottomRightContent(content, product.getFullPrice(), x - TEXT_SPACING_10 - TEXT_SPACING_5, y, width / 2, FONT_20, SODENT_GREEN);

        // LEI
        bottomRightContent(content, LEI, x - TEXT_SPACING_2, y + PDFUtils.textHeight(FONT_20, PAGE_FONT_HELVETICA_BOLD) / 3, width / 2, FONT_10, SODENT_GREEN);
    }

    @Override
    public void requestNewProduct() {
        product = producer.retrieveCharacteristicsProduct().orElse(null);
    }
}
