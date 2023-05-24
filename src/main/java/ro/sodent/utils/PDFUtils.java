package ro.sodent.utils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import ro.sodent.configuration.contents.GenericContentType;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static ro.sodent.constants.PdfConstants.*;

public class PDFUtils {
    private static void insertImageAtLocation(PDPageContentStream contentStream, PDDocument document, String imagePath, float x, float y, float width, float height) throws IOException {
        PDImageXObject image = PDImageXObject.createFromFile(imagePath, document);
        contentStream.drawImage(image, x, y, width, height);
        contentStream.close();
    }

    public static void insertImageAtLocation(PDPageContentStream contentStream, PDImageXObject image, float x, float y, float width, float height) throws IOException {
        contentStream.drawImage(image, x, y, width, height);
    }

    private static void insertImageAtPosition(PDPageContentStream contentStream, PDDocument document, String imagePath, float x, float y, float width, float height) throws IOException {
        BufferedImage image = ImageIO.read(new File(imagePath));
        PDImageXObject imageXObject = LosslessFactory.createFromImage(document, image);
        contentStream.drawImage(imageXObject, x, y, width, height);
    }

    public static void drawLineAtLocation(PDPageContentStream contentStream, float x, float y, float length, float lineWidth, Color color) throws IOException {
        contentStream.setNonStrokingColor(color);
        contentStream.setLineWidth(lineWidth);
        contentStream.moveTo(x, y);
        contentStream.lineTo(x + length, y);
        contentStream.stroke();
    }

    // TESTED METHODS WHICH WORK FINE
    public static void drawTextAtLocation(PDPageContentStream contentStream, String text, float x, float y, PDFont font, float fontSize, Color color, boolean isStrikeThrough) throws IOException {
        if (isStrikeThrough && !text.equalsIgnoreCase("lei")) {
            float priceWidth = PDFUtils.getTextWidth(text, PAGE_FONT_HELVETICA, fontSize);
            float priceHeight = PDFUtils.textHeight(fontSize, PAGE_FONT_HELVETICA);
            strikeThrough(contentStream, x, x + priceWidth, y + (priceHeight/3));
        }

        contentStream.beginText();
        contentStream.setFont(font, fontSize);
        contentStream.setNonStrokingColor(color);
        contentStream.newLineAtOffset(x, y);
        contentStream.showText(text);
        contentStream.endText();
    }

    public static void strikeThrough(PDPageContentStream contentStream, float strikethroughXStart, float strikethroughXEnd, float strikethroughY) throws IOException {
        contentStream.moveTo(strikethroughXStart, strikethroughY);
        contentStream.setStrokingColor(Color.BLACK);
        contentStream.setLineWidth(STRIKETHROUGH_WIDTH);
        contentStream.lineTo(strikethroughXEnd, strikethroughY);
        contentStream.stroke();
    }

    private static void insertTransparentPng(PDDocument document, PDPageContentStream contentStream, String imageFilePath, float x, float y) throws IOException {
        insertTransparentPngCustomSize(document, contentStream, imageFilePath, x, y, TOOTH_WIDTH, TOOTH_HEIGHT);
    }

    public static void insertTransparentPngCustomSize(PDDocument document, PDPageContentStream contentStream, String imageFilePath, float x, float y, float width, float height) throws IOException {

        BufferedImage image = null;
        String executionPath = System.getProperty("user.dir");

        String fullImagePath = imageFilePath.contains(System.getProperty("user.dir")) ? imageFilePath : executionPath + "/" + imageFilePath;
        try {
            image = ImageIO.read(new File(fullImagePath));
        } catch (Exception e) {
            System.out.println("Nu se poate incarca imaginea: " + fullImagePath);
            System.exit(0);
        }

        // Create a new image with a different color space
//        ColorSpace cs = ColorSpace.getInstance(ColorSpace.CS_GRAY);
//        ColorConvertOp op = new ColorConvertOp(cs, null);
//        BufferedImage filteredImage = op.filter(image, null);

        PDImageXObject pdImage = LosslessFactory.createFromImage(document, image);
        contentStream.setNonStrokingColor(0f, 0f, 0f, 0.5f);
        contentStream.drawImage(pdImage, x, y, width, height);
    }

    public static void drawRectangleAtPosition(PDPageContentStream contentStream, float x, float y, float width, float height, Color color, PDDocument document) throws IOException {
        contentStream.setStrokingColor(color);
        contentStream.addRect(x, y, width, height);
        contentStream.stroke();
    }

    public static void drawRectangleWithContent(PDDocument document, PDPageContentStream contentStream, GenericContentType contentType, float x, float y, float width, float height, Color color) throws IOException {
        contentStream.setStrokingColor(color);
        contentStream.addRect(x, y, width, height);
        contentStream.stroke();

        if (contentType != null) {
            contentType.generateContentBox(x, y, width, height);
        }
    }

    public static void drawMultipleRectangleStartingAtPosition(PDPageContentStream contentStream, float x, float y, float width, float height, Color color, int rectangles, PDDocument document) throws IOException {
        float stepX = x;
        float singleWidth = (width - (HORIZONTAL_BOX_SPACING * (rectangles - 1))) / rectangles ;
        for (int i = 0; i < rectangles; i++) {
            drawRectangleAtPosition(contentStream, stepX, y, singleWidth, height, color, document);
            stepX = stepX + singleWidth + HORIZONTAL_BOX_SPACING;
        }
    }

    public static void drawMultipleRectangleWithContent(PDDocument document,
                                                        PDPageContentStream contentStream,
                                                        GenericContentType contentType,
                                                        float x,
                                                        float y,
                                                        float width,
                                                        float height,
                                                        Color color,
                                                        int rectangles) throws IOException {
        float stepX = x;
        float singleWidth = (width - (HORIZONTAL_BOX_SPACING * (rectangles - 1))) / rectangles ;
        for (int i = 0; i < rectangles; i++) {
            drawRectangleWithContent(document, contentStream, contentType, stepX, y, singleWidth, height, color);
            stepX = stepX + singleWidth + HORIZONTAL_BOX_SPACING;
            contentType.requestNewProduct();
        }
    }

    public static void drawTwoUnevenBoxes(PDDocument document,
                                          PDPageContentStream contentStream,
                                          GenericContentType secondBoxContent,
                                          GenericContentType firstBoxContent,
                                          float x,
                                          float y,
                                          float width,
                                          float height,
                                          Color color,
                                          int rectangles,
                                          boolean firstBoxIsBigger) throws IOException {


        float stepX = x;
        float singleWidth = (width - (HORIZONTAL_BOX_SPACING * (rectangles - 2))) / rectangles ;
        float firstRectangleWidth = singleWidth*2;

        if (!firstBoxIsBigger) {
            // Flip box order
            float tempwidth = firstRectangleWidth;
            firstRectangleWidth = singleWidth;
            singleWidth = tempwidth;

            // Flip content order
            GenericContentType tempContentType = secondBoxContent;
            secondBoxContent = firstBoxContent;
            firstBoxContent = tempContentType;
        }

        drawRectangleWithContent(document, contentStream, firstBoxContent, stepX, y, firstRectangleWidth, height, color);
        firstBoxContent.requestNewProduct();

        stepX = stepX + firstRectangleWidth + HORIZONTAL_BOX_SPACING;
        drawRectangleWithContent(document, contentStream, secondBoxContent, stepX, y, singleWidth, height, color);
        secondBoxContent.requestNewProduct();
    }

    public static void drawHeader(PDDocument document, PDPageContentStream contentStream, PDPage page, float headerHeight) throws IOException {
        String comandaOnlinePe = "comanda online pe ";
        String wwwSodentro = " www.sodent.ro";

        File fontFile = new File("AdventPro-Bold.ttf");
        PDType0Font ADVENT_PRO = PDType0Font.load(document, fontFile);


        PDRectangle pageSize = page.getMediaBox();
        contentStream.addRect(0, pageSize.getHeight() + BLEED_SIZE - headerHeight - BLEED_SIZE, pageSize.getWidth(), headerHeight);
        contentStream.setNonStrokingColor(SODENT_GREEN);
        contentStream.fill();

        // Image part of the LOGO = 50 x 50
        PDFUtils.insertTransparentPng(
                document,
                contentStream,
                LOGO_PATH,
                EDGE_SPACING,
                pageSize.getHeight() - headerHeight
        );

        // Text part of the LOGO
        float logo_X = EDGE_SPACING + LOGO_WIDTH + TEXT_SPACING_10;
        float logo_Y = pageSize.getHeight() - (headerHeight - textHeight(FONT_18, PAGE_FONT_HELVETICA) / 2);
        drawTextAtLocation(contentStream, SODENT, logo_X, logo_Y, ADVENT_PRO, FONT_18, Color.WHITE, false);

        // Write the second part of the text from the header
        float wwwSodentRo_X = pageSize.getWidth() - getTextWidth(wwwSodentro, PAGE_FONT_HELVETICA_BOLD, FONT_18) - EDGE_SPACING;
        float wwwSodentRo_Y = pageSize.getHeight() - (headerHeight - textHeight(FONT_18, PAGE_FONT_HELVETICA) / 2);

        // Write the first part of the text from the header
        float comandaOnlinePe_X = wwwSodentRo_X - textWidth(comandaOnlinePe, FONT_12) - TEXT_SPACING_10;
        float comandaOnlinePe_Y = pageSize.getHeight() - (headerHeight - textHeight(FONT_12, PAGE_FONT_HELVETICA) / 2);

        drawTextAtLocation(contentStream, comandaOnlinePe, comandaOnlinePe_X, wwwSodentRo_Y, PAGE_FONT_HELVETICA, FONT_12, Color.WHITE, false);
        drawTextAtLocation(contentStream, wwwSodentro, wwwSodentRo_X, wwwSodentRo_Y, PAGE_FONT_HELVETICA_BOLD, FONT_18, Color.WHITE, false);
    }

    public static void drawFooter(PDDocument document, PDPageContentStream contentStream, float footerHeight, String pageNumber) throws IOException {
        String phoneNumber = "0723 334 202";
        float width = document.getPage(0).getMediaBox().getWidth();

        File fontFile = new File("AdventPro-Bold.ttf");
        PDType0Font ADVENT_PRO = PDType0Font.load(document, fontFile);

        contentStream.addRect(0, 0, width, footerHeight);
        contentStream.setNonStrokingColor(SODENT_GREEN);
        contentStream.fill();


        // Write the first part of the text from the footer
        float phoneNumber_X = (float) EDGE_SPACING;
        float phoneNumber_Y = (footerHeight - (textHeight(FONT_18, PAGE_FONT_HELVETICA_BOLD) / 2) ) / 2;
        drawTextAtLocation(contentStream, phoneNumber, phoneNumber_X, phoneNumber_Y, PAGE_FONT_HELVETICA_BOLD, FONT_18, Color.WHITE, false);

        float sodent_X = width - getTextWidth(SODENT, PAGE_FONT_HELVETICA, FONT_18) - EDGE_SPACING + TEXT_SPACING_10;
        float sodent_Y = (footerHeight - (textHeight(FONT_18, PAGE_FONT_HELVETICA) / 2) ) / 2;
        drawTextAtLocation(contentStream, SODENT, sodent_X, sodent_Y, ADVENT_PRO, FONT_18, Color.WHITE, false);

        float imageX = sodent_X - LOGO_WIDTH - TEXT_SPACING_5;
        PDFUtils.insertTransparentPng(
                document,
                contentStream,
                LOGO_PATH,
                imageX - TEXT_SPACING_5,
                0 + TOOTH_COMPENSATION_Y
        );
    }

    public static void writePageNumber(PDPageContentStream contentStream, float footerHeight, String pageNumber, float width) throws IOException {
        float pageNumber_X = (width - textWidth(pageNumber, FONT_18)) / 2;
        float pageNumber_Y = (footerHeight - (textHeight(FONT_18, PAGE_FONT_HELVETICA_BOLD) / 2) ) / 2;
        drawTextAtLocation(contentStream, pageNumber, pageNumber_X, pageNumber_Y, PAGE_FONT_HELVETICA_BOLD, FONT_18, Color.WHITE, false);
    }

    /**
     * Calculates the text width based on HELVETICA style and given font size
     *
     * @param text - self-explanatory
     * @param fontSize - self-explanatory
     *
     * @return - the width of the text in points
     *
     */
    public static float textWidth(String text, float fontSize) throws IOException {
        float fontMatrixScale = 1000f / PAGE_FONT_HELVETICA_BOLD.getFontDescriptor().getFontBoundingBox().getWidth(); // Get the font matrix scale for Helvetica
        float width = 0;
        try {
            width = PAGE_FONT_HELVETICA_BOLD.getStringWidth(text) * fontMatrixScale;
        } catch (Exception e) {
            System.out.println("Textul nu este suportat: " + text);
            text = " ";
            width = PAGE_FONT_HELVETICA_BOLD.getStringWidth(text) * fontMatrixScale;
        }
        return (width / 1000f * fontSize);
    }


    /**
     * Calculates the text width based on HELVETICA style and given font size
     *
     * @param text - self-explanatory
     * @param fontSize - self-explanatory
     *
     * @return - the width of the text in points
     *
     */
    public static float getTextWidth(String text, PDType1Font font, float fontSize) throws IOException {
        return font.getStringWidth(text) / 1000 * fontSize;
    }

    /**
     * Calculates the text height based on HELVETICA style and given font size
     *
     * @param fontSize   - self-explanatory
     * @param fontFamily - self-explanatory
     *
     * @return - the height of the text in points
     */
    public static float textHeight(float fontSize, PDType1Font fontFamily) {
        return fontFamily.getFontDescriptor().getFontBoundingBox().getHeight() / 1000f * fontSize;
    }
}