package ro.sodent.page.boxcontent;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.data.producer.DataProducer;
import ro.sodent.data.producer.ProductPair;
import ro.sodent.data.model.PdfProduct;
import ro.sodent.utils.PDFUtils;
import ro.sodent.utils.TextUtils;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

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
    private ProductPair pair;
    private final DataProducer producer;

    private static final int namingLineLength = 30;
    private static final int descriptionLineLength = 37;

    public TwoThirdRowBox(PDDocument document, PDPageContentStream content, DataProducer producer) {
        this.content = content;
        this.document = document;
        this.pair = producer.retrievePair().orElse(null);
        this.producer = producer;
    }

    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        if (pair == null) {
            System.out.println("Nu mai sunt perechi de produse pentru generarea continutului");
            return;
        }

        PdfProduct leftProduct = pair.leftProduct;
        PdfProduct rightProduct = pair.rightProduct;

        System.out.println("Se proceseaza produsele: " + leftProduct.getProductLink());
        System.out.println("Se proceseaza produsele: " + rightProduct.getProductLink());

        // TODO: Implement discount logic
        // Generate content for the top line
        topRightContent(content, leftProduct.getDiscountPercentage(), x, y, width, height, FONT_12, BOX_MAGIN); // OK
        topLeftImageContent(document, content, leftProduct.getBrandImagePath(), x + width / 2 - BRAND_HEIGHT_SMALL, y, height); // OK
        topLeftImageContent(document, content, rightProduct.getBrandImagePath(), x, y, height); // OK

        // Generate content for the image (70 x 70) PRODUCT 1
        centeredImage(document, content, leftProduct.getImagePath(), x, y, width / 2, height, true, false); // OK

        // Generate content for the image (70 x 70) PRODUCT 2
        centeredImage(document, content, rightProduct.getImagePath(), x + width / 2, y, width / 2, height, true, false); // OK

        // Plus sign in between the products
        centeredImage(document, content, PLUS_IMAGE_PATH, x, y, width, height, true, true); // OK

        List<String> leftNamingLines = TextUtils.splitString(leftProduct.getProductNameLine1(), namingLineLength);
        List<String> leftDescriptionLines = TextUtils.splitString(leftProduct.getProductDescLine1(), descriptionLineLength);

        List<String> rightNamingLines = TextUtils.splitString(rightProduct.getProductNameLine1(), namingLineLength);
        List<String> rightDescriptionLines = TextUtils.splitString(rightProduct.getProductDescLine1(), descriptionLineLength);

        float offsetY = y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD);
        // Generate content for the product name (PRODUCT 1)
        centeredNaming(content, Arrays.asList(leftNamingLines.get(0), leftNamingLines.get(1)), x, offsetY, width / 2, FONT_10, PAGE_FONT_HELVETICA); // OK

        // Generate content for the product name (PRODUCT 2)
        centeredNaming(content, Arrays.asList(rightNamingLines.get(0), rightNamingLines.get(1)), x + width / 2, offsetY, width / 2, FONT_10, PAGE_FONT_HELVETICA); // OK

        // Generate content for the product description (PRODUCT 1)
        centeredDescription(content, Arrays.asList(leftDescriptionLines.get(0), leftDescriptionLines.get(1)), x, offsetY, width / 2, FONT_7_5); // OK

        // Generate content for the product description (PRODUCT 2)
        centeredDescription(content, Arrays.asList(rightDescriptionLines.get(0), rightDescriptionLines.get(1)), x + width / 2, offsetY, width / 2, FONT_7_5); // OK

        String strikethroughPrice = addPrices(leftProduct.getStrikeThroughPrice().trim(), rightProduct.getStrikeThroughPrice().trim());
        String discountedPrice = addPrices(leftProduct.getFullPrice().trim(), rightProduct.getFullPrice().trim());

        // STRIKETHROUGH PRICE
        float fullPriceX = x + width / 2 - PDFUtils.getTextWidth(strikethroughPrice, PAGE_FONT_HELVETICA, FONT_9) - TEXT_SPACING_5 - TEXT_SPACING_10 * 2;
        bottomLeftContent(content, strikethroughPrice, fullPriceX, y, FONT_9); // OK

        // STRIKETHROUGH LEI
        float leftSuffix_X = fullPriceX + PDFUtils.getTextWidth(strikethroughPrice, PAGE_FONT_HELVETICA_BOLD, FONT_9) + TEXT_SPACING_2;
        bottomLeftContent(content, LEI, leftSuffix_X, y + PDFUtils.textHeight(FONT_9, PAGE_FONT_HELVETICA) / 3, FONT_5);

        // PRICE
        float discountedPriceX = x - width / 2 + PDFUtils.getTextWidth(discountedPrice, PAGE_FONT_HELVETICA_BOLD, FONT_15) + TEXT_SPACING_5;
        bottomRightContent(content, discountedPrice, discountedPriceX, y, width, FONT_15, SODENT_GREEN); // OK

        // LEI
        bottomRightContent(content, LEI, discountedPriceX + TEXT_SPACING_10, y + PDFUtils.textHeight(FONT_15, PAGE_FONT_HELVETICA_BOLD) / 3, width, FONT_8, SODENT_GREEN);
    }

    @Override
    public void requestItem() {
        pair = producer.retrievePair().orElse(null);
    }

    private String addPrices(String leftPrice, String rightPrice) {
        long roundedValue = Math.round((Double.parseDouble(leftPrice) + Double.parseDouble(rightPrice)));
        return String.valueOf(roundedValue);
    }
}