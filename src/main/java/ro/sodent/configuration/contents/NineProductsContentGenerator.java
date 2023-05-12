package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.datamodel.Product;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

import static ro.sodent.constants.PdfConstants.*;

public class NineProductsContentGenerator {

    public static void generateContentBox(Product product, float x, float y, float width, float height) {
        // Generate coordinates for the first line

        // Generate coordinates for the image

        // Generate coordinates for the product name Line_1

        // Generate coordinates for the product name Line_2

        // Generate coordinates for the product description Line_1

        // Generate coordinates for the product description Line_2
    }


    private void bottomLeftContent(PDPageContentStream contentStream, String text, float x, float y) throws IOException {
        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                x + TEXT_SPACING_5,
                y + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.BLACK);
    }

    private void bottomRightContent(PDPageContentStream contentStream, String text, float x, float y, float width) throws IOException {
        PDFUtils.drawTextAtLocation(contentStream,
                text,
                x + width - PDFUtils.textWidth(text, FONT_12) - TEXT_SPACING_10 - TEXT_SPACING_5,
                y + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.BLACK);
    }

    private void topLeftTextContent(PDPageContentStream contentStream, String text, float x, float y, float height) throws IOException {
        float textHeight = PDFUtils.textHeight(FONT_12, PAGE_FONT_HELVETICA_BOLD);
        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                x + TEXT_SPACING_5,
                y + height - textHeight,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.BLACK);
    }

    private void topLeftImageContent(PDDocument document, PDPageContentStream contentStream, String text, float x, float y, float height) throws IOException {
        PDFUtils.insertTransparentPngCustomSize(
                document,
                contentStream,
                "dintele.png",
                x + TEXT_SPACING_5,
                y + height - PDFUtils.textHeight(FONT_10, PAGE_FONT_HELVETICA_BOLD) - 2,
                PDFUtils.textWidth("Top Left", FONT_10),
                PDFUtils.textHeight(FONT_10, PAGE_FONT_HELVETICA_BOLD));
    }

    private void topRightContent(PDPageContentStream contentStream, String text, float x, float y, float width, float height) throws IOException {
        float textHeight = PDFUtils.textHeight(FONT_12, PAGE_FONT_HELVETICA_BOLD);
        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                x + width - PDFUtils.textWidth("Bottom Left", FONT_12) - TEXT_SPACING_10 - TEXT_SPACING_5,
                y + height - textHeight, PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.BLACK);

        contentStream.setStrokingColor(Color.BLACK);
        contentStream.addRect(
                x + width - PDFUtils.textWidth(" Top Right ", FONT_10) - TEXT_SPACING_10 - TEXT_SPACING_5,
                y + height - PDFUtils.textHeight(FONT_12, PAGE_FONT_HELVETICA_BOLD) - 2,
                PDFUtils.textWidth(" Top Right ", FONT_12) + 3,
                PDFUtils.textHeight(FONT_12, PAGE_FONT_HELVETICA_BOLD)
        );
        contentStream.stroke();
    }


    private void centeredDescription(PDPageContentStream contentStream, List<String> twoLineDescription, float x, float y, float width) throws IOException {
        List<String> formattedList = formattList(twoLineDescription);
        String firstLine = formattedList.get(0);
        String secondLine = formattedList.get(1);

        PDFUtils.drawTextAtLocation(contentStream, secondLine,
                x + (width - PDFUtils.textWidth(secondLine, FONT_6)) / 2,
                y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD) + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_6,
                Color.BLACK);

        PDFUtils.drawTextAtLocation(contentStream, firstLine,
                x + (width - PDFUtils.textWidth(firstLine, FONT_6)) / 2,
                y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD) * 2 + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_6,
                Color.BLACK);
    }

    private void centeredNaming(PDPageContentStream contentStream, List<String> twoLineNaming, float x, float y, float width) throws IOException {
        List<String> formattedList = formattList(twoLineNaming);
        String firstLine = formattedList.get(0);
        String secondLine = formattedList.get(1);

        PDFUtils.drawTextAtLocation(contentStream, secondLine,
                x + (width - PDFUtils.textWidth(firstLine, FONT_8)) / 2,
                y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD) * 3 + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_8,
                Color.BLACK);

        PDFUtils.drawTextAtLocation(contentStream, secondLine,
                x + (width - PDFUtils.textWidth(firstLine, FONT_8)) / 2,
                y + PDFUtils.textHeight(FONT_8, PAGE_FONT_HELVETICA_BOLD) * 4 + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_8,
                Color.BLACK);
    }

    private void centeredImage (PDDocument document, PDPageContentStream contentStream, String imagePath, float x, float y, float width, float height, Color color) throws IOException {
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
            lines.add(!line.isEmpty() ? " " : line);
            counter++;
        }

        if (counter == 1) {
            lines.add(" ");
        }

        return lines;
    }



}
