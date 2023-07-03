package ro.sodent.page.boxcontent;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static ro.sodent.constants.PdfConstants.*;

public abstract class GenericContentType {

    public abstract void generateContentBox(float x, float y, float width, float height) throws IOException;

    public abstract void requestItem();

    public void bottomLeftContent(PDPageContentStream contentStream, String text, float x, float y, float fontSize) throws IOException {
        float priceX = x + BOX_MAGIN + BOX_MAGIN;
        float priceY = y + BOX_MAGIN;
        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                priceX,
                priceY,
                PAGE_FONT_HELVETICA,
                fontSize,
                Color.BLACK,
                true);
    }

    public void bottomRightContent(PDPageContentStream contentStream, String text, float x, float y, float width, float fontSize, Color color) throws IOException {
        PDFUtils.drawTextAtLocation(contentStream,
                text,
                x + width - PDFUtils.getTextWidth(text, PAGE_FONT_HELVETICA_BOLD, fontSize) - BOX_MAGIN,
                y + BOX_MAGIN,
                PAGE_FONT_HELVETICA_BOLD,
                fontSize,
                color,
                false);
    }

    public void topLeftImageContent(PDDocument document, PDPageContentStream contentStream, String imagePath, float x, float y, float height) throws IOException {

        float scalingFactor = getScalingFactor(document, height);
        float imageHeight = BRAND_HEIGHT_SMALL;
        float imageWidth = BRAND_WIDTH_SMALL;
        if (scalingFactor < 3) {
            imageHeight = BRAND_HEIGHT_BIG;
            imageWidth = BRAND_WIDTH_BIG;
        } else if (scalingFactor < 4) {
            imageHeight = BRAND_HEIGHT_MEDIUM;
            imageWidth = BRAND_WIDTH_MEDIUM;
        }

        PDFUtils.insertTransparentPngCustomSize(
                document,
                contentStream,
                imagePath,
                x + BOX_MAGIN,
                y + height - imageHeight - BOX_MAGIN,
                imageWidth,
                imageHeight);
    }

    public void topRightContent(PDPageContentStream contentStream, String text, float x, float y, float width, float height, float fontSize, float centeringY) throws IOException {

        String spacedText = "   " + text + "   ";
        float textWidth = PDFUtils.getTextWidth(spacedText, PAGE_FONT_HELVETICA_BOLD, fontSize);
        float textHeight = PDFUtils.textHeight(fontSize, PAGE_FONT_HELVETICA_BOLD);

        float rectX = x + width - textWidth - BOX_MAGIN;
        float rectY = y + height - textHeight - BOX_MAGIN;
        contentStream.setNonStrokingColor(SODENT_GREEN);
        contentStream.addRect(
                rectX,
                rectY,
                textWidth,
                textHeight
        );
        contentStream.fill();

        PDFUtils.drawTextAtLocation(
                contentStream,
                spacedText,
                rectX,
                rectY + centeringY,
                PAGE_FONT_HELVETICA_BOLD,
                fontSize,
                Color.WHITE, false);

    }

    public void centeredBoxedContent(PDPageContentStream contentStream, String text, float x, float y, float fontSize, float centeringY, Color textColor, PDType1Font fontStyle, float boxWidth) throws IOException {

        String spacedText = "   " + text + "   ";
        float textHeight = PDFUtils.textHeight(fontSize + 2, fontStyle);

        contentStream.addRect(
                x,
                y,
                boxWidth,
                textHeight
        );

        PDFUtils.drawTextAtLocation(
                contentStream,
                spacedText,
                x,
                y + centeringY,
                fontStyle,
                fontSize,
                textColor, false);

    }

    public void centeredDescription(PDPageContentStream contentStream, java.util.List<String> twoLineDescription, float x, float y, float width, float font) throws IOException {
        java.util.List<String> formattedList = formattList(twoLineDescription);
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

    /**
     * This code will place one line of text inside a box, on the top row and center it
     * The line of text will be prefixed with: Pret standard: XX
     */
    public void centeredOneLineText(PDPageContentStream contentStream, String text, float x, float y, float width, float height, float fontSize) throws IOException {
        float prefixX = x + (width - PDFUtils.textWidth("Pret standard:  " + text, fontSize)) / 2;
        float offsetY = 2;
        PDFUtils.drawTextAtLocation(contentStream,
                "Pret standard:  ",
                prefixX,
                y + height - PDFUtils.textHeight(fontSize + offsetY, PAGE_FONT_HELVETICA),
                PAGE_FONT_HELVETICA,
                fontSize,
                Color.BLACK, false);

        PDFUtils.drawTextAtLocation(contentStream, text,
                prefixX + PDFUtils.textWidth("Pret standard:  " + text, fontSize),
                y + height - PDFUtils.textHeight(fontSize + offsetY, PAGE_FONT_HELVETICA),
                PAGE_FONT_HELVETICA,
                fontSize,
                Color.BLACK, false);
    }

    public void centeredNaming(PDPageContentStream contentStream, List<String> twoLineNaming, float x, float y, float width, float font, PDType1Font fontStyle) throws IOException {
        java.util.List<String> formattedList = formattList(twoLineNaming);
        String firstLine = formattedList.get(0);
        String secondLine = formattedList.get(1);
        float textWidthFirstLine = PDFUtils.getTextWidth(firstLine, fontStyle, font);
        float textWidthSecondLine = PDFUtils.getTextWidth(secondLine, fontStyle, font);
        float textHeight = PDFUtils.textHeight(font, fontStyle);

        PDFUtils.drawTextAtLocation(contentStream, secondLine,
                x + (width - textWidthSecondLine) / 2,
                y + textHeight * 3 + TEXT_SPACING_5,
                fontStyle,
                font,
                SODENT_GREEN, false);

        PDFUtils.drawTextAtLocation(contentStream, firstLine,
                x + (width - textWidthFirstLine) / 2,
                y + textHeight * 4 + TEXT_SPACING_5,
                fontStyle,
                font,
                SODENT_GREEN, false);
    }

    public void centeredImage (PDDocument document, PDPageContentStream contentStream, String imagePath, float x, float y, float width, float height, boolean textUnderTheImage, boolean isPlusImage) throws IOException {

        float centerX = x + (width / 2); // x-coordinate of the center of the outer rectangle
        float centerY = y + (height / 2); // y-coordinate of the center of the outer rectangle

        float scalingFactor = getScalingFactor(document, height);
        float innerHeight = CENTERED_IMAGE_SMALL; // height of the inner rectangle
        float innerWidth = CENTERED_IMAGE_SMALL; // width of the inner rectangle
        if (scalingFactor < 3) {
            innerHeight = CENTERED_IMAGE_BIG;
            innerWidth = CENTERED_IMAGE_BIG;
        } else if (scalingFactor < 4) {
            innerHeight = CENTERED_IMAGE_MEDIUM;
            innerWidth = CENTERED_IMAGE_MEDIUM;
        }

        if (isPlusImage) {
            innerHeight = LOGO_HEIGHT;
            innerWidth = LOGO_WIDTH;
        }

        float innerX = centerX - (innerWidth / 2); // x-coordinate of the top-left corner of the inner rectangle
        float innerY = centerY - (innerHeight / 2);

        if (textUnderTheImage) {
            innerY = innerY + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD) * 2;
        }

        PDFUtils.insertTransparentPngCustomSize(
                document,
                contentStream,
                imagePath,
                innerX,
                innerY,
                innerWidth,
                innerHeight);
    }

    public void centeredBrand (PDDocument document, PDPageContentStream contentStream, String imagePath, float x, float y, float width, float height) throws IOException {

        float centerX = x + (width / 2); // x-coordinate of the center of the outer rectangle
        float centerY = y + (height / 2); // y-coordinate of the center of the outer rectangle

        float scalingFactor = 0.9f;
        float innerHeight = BRANDS_PAGE_IMAGE_HEIGHT * scalingFactor;
        float innerWidth = BRANDS_PAGE_IMAGE_WIDTH * scalingFactor;

        float innerX = centerX - (innerWidth / 2); // x-coordinate of the top-left corner of the inner rectangle
        float innerY = centerY - (innerHeight / 2);

        PDFUtils.insertTransparentPngCustomSize(
                document,
                contentStream,
                imagePath,
                innerX,
                innerY,
                innerWidth,
                innerHeight);
    }

    public void insertCoverImage(PDDocument document, PDPageContentStream contentStream, String imagePath, float x, float y, float width, float height) throws IOException {
        PDFUtils.insertTransparentPngCustomSize(
                document,
                contentStream,
                imagePath,
                x,
                y,
                width,
                height);
    }

    public void leftCenteredDescription(PDPageContentStream contentStream, List<String> descriptionLines, float x, float y, float width, float height, float font) throws IOException {
        float centerY = y + (height / 2); // y-coordinate of the center of the outer rectangle
        float textHeight = PDFUtils.textHeight(font, PAGE_FONT_HELVETICA_BOLD);
        float innerHeight = 70; // height of the inner rectangle
        float innerY = centerY - (innerHeight / 2);

        centeredDescription(contentStream, descriptionLines, x + width/2, innerY - 2 * textHeight, width/2, font);
    }

    public void leftCenteredNaming(PDPageContentStream contentStream, List<String> descriptionLines, float x, float y, float width, float height) throws IOException {
        float centerY = y + (height / 2); // y-coordinate of the center of the outer rectangle
        float innerHeight = 70; // height of the inner rectangle
        float innerY = centerY - (innerHeight / 2);

        centeredNaming(contentStream, descriptionLines, x + width/2, innerY, width/2, FONT_9, PAGE_FONT_HELVETICA);
    }

    public void leftCenteredCharacteristics(PDPageContentStream contentStream,
                                            List<String> productName,
                                            List<String> characteristicsLines,
                                            float x,
                                            float y,
                                            float width,
                                            float height,
                                            float font,
                                            PDType1Font fontStyle,
                                            PDType1Font fontStyleCrahacteristics) throws IOException {

        // TODO: validate productName and characteristicsLines
        float topComponentHeight = PDFUtils.textHeight(FONT_24, PAGE_FONT_HELVETICA_BOLD);
        float startingY = y + height - topComponentHeight - HORIZONTAL_BOX_SPACING;  // Position of Y under the discount and going down from there
        float contentHeight = 0 + topComponentHeight + HORIZONTAL_BOX_SPACING;

        float stepY = PDFUtils.textHeight(font, fontStyle);
        PDFUtils.drawTextAtLocation(contentStream, productName.get(0),
                x + centerTextContent(productName.get(0), width, font, fontStyle),
                startingY,
                fontStyleCrahacteristics,
                font,
                SODENT_GREEN, false);

        float namingLine2_Y = startingY - stepY;
        contentHeight += stepY;
        PDFUtils.drawTextAtLocation(contentStream, productName.get(1),
                x + centerTextContent(productName.get(1), width, font, fontStyle),
                namingLine2_Y,
                fontStyleCrahacteristics,
                font,
                SODENT_GREEN, false);


        float characteristicsX = x + TEXT_SPACING_10;
        float characteristicsY = namingLine2_Y - stepY * 2;
        contentHeight += stepY * 2;
        PDFUtils.drawTextAtLocation(contentStream, "Caracteristici:",
                characteristicsX,
                characteristicsY,
                fontStyleCrahacteristics,
                font - 6,
                Color.BLACK,
                false);

        characteristicsY -= stepY;
        contentHeight += stepY;

        int rowsLeft = (int) ((height - contentHeight) / stepY);
        int processedCharacteristics = 0;
        for (String characteristics : characteristicsLines) {
            if (rowsLeft > 0) {
                if (rowsLeft == 1 && characteristicsLines.size() - processedCharacteristics > 1) {
                    PDFUtils.drawTextAtLocation(contentStream, MAI_MULTE_DETALII,
                            characteristicsX,
                            characteristicsY,
                            fontStyleCrahacteristics,
                            font - 7,
                            Color.BLACK, false);
                    break;
                }

                PDFUtils.drawTextAtLocation(contentStream, " - " + characteristics,
                        characteristicsX,
                        characteristicsY,
                        fontStyleCrahacteristics,
                        font - 7,
                        Color.BLACK, false);
                characteristicsY -= stepY;
                contentHeight += stepY;
                rowsLeft--;
                processedCharacteristics++;
            }
        }
    }

    private static float centerTextContent(String textToBeCentered, float width, float font, PDType1Font fontStyle) throws IOException {
        return (width / 2) / 2 - PDFUtils.getTextWidth(textToBeCentered, fontStyle, font) / 2;
    }

    public static float getScalingFactor(PDDocument document, float height) {
        return document.getPage(0).getMediaBox().getHeight() / height;
    }

    private java.util.List<String> formattList(java.util.List<String> twoLineText) {
        int counter = 0;
        List<String> lines = new ArrayList<>();
        for (String line : twoLineText) {
            if(counter == 2) {
                return lines;
            }
            lines.add(line == null || line.isEmpty() ? " " : line);
            counter++;
        }

        if (counter == 1) {
            lines.add(" ");
        }

        return lines;
    }
}
