package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;
import java.util.Arrays;

import static ro.sodent.constants.PdfConstants.*;

public class TypeThreeContent extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private final PdfProduct product;

    public TypeThreeContent(PDDocument document, PDPageContentStream content, PdfProduct product) {
        this.content = content;
        this.document = document;
        this.product = product;
    }

    @Override
    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        float textWidth = PDFUtils.getTextWidth("   " + product.getDiscountPercentage() + "   ", PAGE_FONT_HELVETICA_BOLD, FONT_12);

        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height);
        topRightContent(content, product.getDiscountPercentage(), x + textWidth / 2, y, width / 2, height);

        // Insert the image in the left half of the box and center it
        centeredImage(document, content, product.getImagePath(), x, y, width / 2, height, false);

        // Insert naming and description if the right half of the box and center it
        leftCenteredCharacteristics(content,
                Arrays.asList(product.getProductNameLine1(), product.getProductNameLine2()),
                Arrays.asList(product.getProductDescLine1(), product.getProductDescLine2(), product.getProductNameLine1(), product.getProductNameLine2()),
                x + width / 2,
                y,
                width,
                height,
                FONT_14,
                PAGE_FONT_HELVETICA_BOLD,
                PAGE_FONT_HELVETICA);

        // Centering the prices can be done by altering x from bottomLeftContent() and width from bottomRightContent()
        bottomLeftContent(content, product.getStrikeThroughPrice(), x, y);
        bottomRightContent(content, product.getFullPrice(), x, y, width);
    }
}
