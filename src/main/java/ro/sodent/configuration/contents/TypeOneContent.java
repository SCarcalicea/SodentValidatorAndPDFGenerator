package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.IOException;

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
public class TypeOneContent implements GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private final PdfProduct product;

    public TypeOneContent(PDDocument document, PDPageContentStream content, PdfProduct product) {
        this.content = content;
        this.document = document;
        this.product = product;
    }

    public void generateContentBox(float x, float y, float width, float height) throws IOException {

        // Generate content for the top line
        topRightContent(content, product.getDiscountPercentage(), x, y, width, height); // OK
        topLeftImageContent(document, content, product.getBrandImagePath(), x, y, height); // OK

        // Generate content for the image (70 x 70)
        centeredImage(document, content, product.getImagePath(), x, y, width, height); // OK

        // Generate content for the product name
        centeredNaming(content, Arrays.asList(product.getProductNameLine1(), product.getProductNameLine2()), x, y, width); // OK

        // Generate content for the product description
        centeredDescription(content, Arrays.asList(product.getProductDescLine1(), product.getProductDescLine2()), x, y, width, FONT_6); // OK

        // Generate content for the bottom line
        bottomLeftContent(content, product.getStrikeThroughPrice(), x, y); // OK
        bottomRightContent(content, product.getFullPrice(), x, y, width); // OK

    }

    private void bottomLeftContent(PDPageContentStream contentStream, String text, float x, float y) throws IOException {
        String prefix = "Pret: ";
        float prefixWidth = PDFUtils.getTextWidth(prefix, PAGE_FONT_HELVETICA, FONT_6);

        PDFUtils.drawTextAtLocation(
                contentStream,
                "Pret: ",
                x + BOX_MAGIN,
                y + BOX_MAGIN,
                PAGE_FONT_HELVETICA,
                FONT_6,
                Color.BLACK, false);

        float priceX = x + BOX_MAGIN + prefixWidth + BOX_MAGIN;
        float priceY = y + BOX_MAGIN;
        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                priceX,
                priceY,
                PAGE_FONT_HELVETICA,
                FONT_6,
                Color.BLACK,
                true);
    }

    private void bottomRightContent(PDPageContentStream contentStream, String text, float x, float y, float width) throws IOException {
        PDFUtils.drawTextAtLocation(contentStream,
                text,
                x + width - PDFUtils.getTextWidth(text, PAGE_FONT_HELVETICA_BOLD, FONT_10) - BOX_MAGIN,
                y + BOX_MAGIN,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_10,
                Color.RED, false);
    }

    private void topLeftImageContent(PDDocument document, PDPageContentStream contentStream, String imagePath, float x, float y, float height) throws IOException {
        float textHeight = PDFUtils.textHeight(FONT_10, PAGE_FONT_HELVETICA_BOLD);
        float textWidth = PDFUtils.getTextWidth("TOP LEFT", PAGE_FONT_HELVETICA_BOLD, FONT_12);

        PDFUtils.insertTransparentPngCustomSize(
                document,
                contentStream,
                imagePath,
                x + BOX_MAGIN,
                y + height - textHeight - BOX_MAGIN,
                textWidth,
                textHeight);
    }

    private void topRightContent(PDPageContentStream contentStream, String text, float x, float y, float width, float height) throws IOException {

        String spacedText = "  " + text + "  ";
        float textWidth = PDFUtils.getTextWidth(spacedText, PAGE_FONT_HELVETICA_BOLD, FONT_12);
        float textHeight = PDFUtils.textHeight(FONT_12, PAGE_FONT_HELVETICA_BOLD);

        float rectX = x + width - textWidth - BOX_MAGIN;
        float rectY = y + height - textHeight - BOX_MAGIN;
        contentStream.setNonStrokingColor(Color.RED);
        contentStream.addRect(
                rectX,
                rectY,
                textWidth,
                textHeight
        );
        contentStream.fill();

        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                rectX + BOX_MAGIN + BOX_MAGIN,
                rectY + BOX_MAGIN,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.WHITE, false);

    }

    private void centeredDescription(PDPageContentStream contentStream, List<String> twoLineDescription, float x, float y, float width, float font) throws IOException {
        List<String> formattedList = formattList(twoLineDescription);
        String firstLine = formattedList.get(0);
        String secondLine = formattedList.get(1);

        PDFUtils.drawTextAtLocation(contentStream, secondLine,
                x + (width - PDFUtils.textWidth(secondLine, font)) / 2,
                y + PDFUtils.textHeight(font + 2, PAGE_FONT_HELVETICA) + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA,
                font,
                Color.BLACK, false);

        PDFUtils.drawTextAtLocation(contentStream, firstLine,
                x + (width - PDFUtils.textWidth(firstLine, font)) / 2,
                y + PDFUtils.textHeight(font + 2, PAGE_FONT_HELVETICA) * 2 + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA,
                font,
                Color.BLACK, false);
    }

    private void centeredNaming(PDPageContentStream contentStream, List<String> twoLineNaming, float x, float y, float width) throws IOException {
        List<String> formattedList = formattList(twoLineNaming);
        String firstLine = formattedList.get(0);
        String secondLine = formattedList.get(1);
        float textWidthFirstLine = PDFUtils.getTextWidth(firstLine, PAGE_FONT_HELVETICA_BOLD, FONT_8);
        float textWidthSecondLine = PDFUtils.getTextWidth(secondLine, PAGE_FONT_HELVETICA_BOLD, FONT_8);
        float textHeight = PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD);

        PDFUtils.drawTextAtLocation(contentStream, secondLine,
                x + (width - textWidthSecondLine) / 2,
                y + textHeight * 3 + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_8,
                Color.BLACK, false);

        PDFUtils.drawTextAtLocation(contentStream, secondLine,
                x + (width - textWidthFirstLine) / 2,
                y + textHeight * 4 + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_8,
                Color.BLACK, false);
    }

    private void centeredImage (PDDocument document, PDPageContentStream contentStream, String imagePath, float x, float y, float width, float height) throws IOException {
        float centerX = x + (width / 2); // x-coordinate of the center of the outer rectangle
        float centerY = y + (height / 2); // y-coordinate of the center of the outer rectangle
        float innerWidth = 70; // width of the inner rectangle
        float innerHeight = 70; // height of the inner rectangle
        float innerX = centerX - (innerWidth / 2); // x-coordinate of the top-left corner of the inner rectangle
        float innerY = centerY - (innerHeight / 2);

        PDFUtils.insertTransparentPngCustomSize(
                document,
                contentStream,
                imagePath,
                innerX,
                innerY + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD) * 2,
                innerWidth,
                innerHeight);
    }

    private List<String> formattList(List<String> twoLineText) {
        int counter = 0;
        List<String> lines = new ArrayList<>();
        for (String line : twoLineText) {
            if(counter == 2) {
                return lines;
            }
            lines.add(line.isEmpty() ? " " : line);
            counter++;
        }

        if (counter == 1) {
            lines.add(" ");
        }

        return lines;
    }

}