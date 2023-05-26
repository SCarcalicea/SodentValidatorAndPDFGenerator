package ro.sodent.page.boxcontent;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import ro.sodent.data.model.PdfProduct;
import ro.sodent.data.producer.DataProducer;
import ro.sodent.utils.PDFUtils;
import ro.sodent.utils.TextUtils;

import java.awt.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static ro.sodent.constants.PdfConstants.*;

/**
 *
 * This content generator is meant to generate content for a box that take half(1/2) of the width from the content of the page
 * Top left: brand
 * Top right: discount
 * Top center: standard price
 * Center-left: image of product
 * Center right: 4 rows of text (2 for naming and 2 for description)
 * Bottom center: table with 3 columns and 2 rows
 *
 */
public class ComplexHalfRowBox extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private PdfProduct product;
    private final DataProducer producer;

    private static final int namingLineLength = 30;
    private static final int descriptionLineLength = 37;

    public ComplexHalfRowBox(PDDocument document, PDPageContentStream content, DataProducer producer) {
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
        centeredOneLineText(content, product.getStrikeThroughPrice(), x, y, width, height, FONT_10);

        // Insert the image in the left half of the box and center it
        centeredImage(document, content, product.getImagePath(), x, y, width / 2, height, false, false);

        float nameDescriptionY = y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA);

        List<String> namingLines = TextUtils.splitString(product.getProductNameLine1(), namingLineLength);
        List<String> descriptionLines = TextUtils.splitString(product.getProductDescLine1(), descriptionLineLength);

        // Insert naming and description if the right half of the box and center it
        leftCenteredDescription(content, Arrays.asList(descriptionLines.get(0), descriptionLines.get(1)), x, nameDescriptionY, width, height, FONT_7_5);
        leftCenteredNaming(content, Arrays.asList(namingLines.get(0), namingLines.get(1)), x, nameDescriptionY, width, height);


        PDType1Font fontStyle = PAGE_FONT_HELVETICA;
        float fontSize = FONT_10;
        float cantitateWidth = PDFUtils.getTextWidth("   Cantitate   ", fontStyle, fontSize);
        float pretRedusWidth = PDFUtils.getTextWidth("   Pret redus / bucata   ", fontStyle, fontSize);
        float aiEconomisitWidth = PDFUtils.getTextWidth("   ai economisit   ", fontStyle, fontSize);

        float leftOver = width - cantitateWidth - pretRedusWidth - aiEconomisitWidth;
        float starting_X = x + leftOver/2;

        String bucati = "3";
        String pret = "25";
        String economie = "13";

        // Table Content
        y+= (float) HORIZONTAL_BOX_SPACING;
        centeredBoxedContent(content, "      " + bucati + "       ", starting_X, y, fontSize, BOX_MAGIN, Color.BLACK, PAGE_FONT_HELVETICA_BOLD, cantitateWidth);
        centeredBoxedContent(content, "          " + appendLei(pret) + "       ", starting_X + cantitateWidth, y, fontSize, BOX_MAGIN, SODENT_GREEN, fontStyle, pretRedusWidth);
        centeredBoxedContent(content, "      " + appendLei(economie) + "     ", starting_X + cantitateWidth + pretRedusWidth, y, fontSize, BOX_MAGIN, Color.BLACK, fontStyle, aiEconomisitWidth);

        // Table Header
        float textHeight = PDFUtils.textHeight(fontSize + 2, fontStyle);
        float starting_Y = y + textHeight;
        centeredBoxedContent(content, "Cantitate", starting_X, starting_Y, fontSize, BOX_MAGIN, Color.BLACK, PAGE_FONT_HELVETICA, cantitateWidth);
        centeredBoxedContent(content, "Pret redus / bucata", starting_X + cantitateWidth, starting_Y, fontSize, BOX_MAGIN, Color.BLACK, fontStyle, pretRedusWidth);
        centeredBoxedContent(content, "ai economisit", starting_X + cantitateWidth + pretRedusWidth, starting_Y, fontSize, BOX_MAGIN, Color.BLACK, fontStyle, aiEconomisitWidth);

    }

    private String appendLei(String text) {
        return text + " lei";
    }

    @Override
    public void requestItem() {
        product = producer.retrieveDummyProduct();
    }
}
