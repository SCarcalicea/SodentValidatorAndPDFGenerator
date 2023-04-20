package ro.sodent;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;
import org.jsoup.Connection;
import org.jsoup.Jsoup;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PdfGeneratorTest {

    public static void main(String [] args) throws IOException, DocumentException {

        String executionPath = System.getProperty("user.dir");
        System.out.print("Executing at =>"+executionPath.replace("\\", "/"));
        String imageLocation = executionPath + "\\image.jpg";

        //Open a URL Stream
        Connection.Response resultImageResponse = Jsoup.connect("https://sodent.ro/img/58802Poza-77.jpg")
                .ignoreContentType(true).execute();

        // output here
        FileOutputStream out = (new FileOutputStream(imageLocation));
        out.write(resultImageResponse.bodyAsBytes());  // resultImageResponse.body() is where the image's contents are.
        out.close();

        Document document = new Document(PageSize.A4);
        PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream("iTextTable.pdf"));
        writer.setPageEvent(new PDFBackground());

        document.open();

        for (int i = 0; i < 10; i++) {
            generatePage(imageLocation, document);
        }

        document.close();

    }

    private static void generatePage(String imageLocation, Document document) throws DocumentException, IOException {
        // Page 1
        // Create table
        PdfPTable page1Table = new PdfPTable(2);
        page1Table.setWidthPercentage(110);

        // Make room for header
        Paragraph beginningParagraph = new Paragraph();
        addEmptyLine(beginningParagraph);

        // Create table rows
        addCustomRows(page1Table, imageLocation);
        addCustomRows(page1Table, imageLocation);

        // Emd the page
        Paragraph endingParagraph = new Paragraph();
        addEmptyLine(endingParagraph);

        // Save
        document.add(beginningParagraph);
        document.add(page1Table);
        document.add(endingParagraph);
    }

    private static void addCustomRows(PdfPTable table, String imageLocation) throws DocumentException, IOException {
        Path path = Paths.get(imageLocation);
        Image img = Image.getInstance(path.toAbsolutePath().toString());
        img.scalePercent(35);

        PdfPTable productTableCell = generateProductCell(img);

        PdfPCell leftCell = new PdfPCell(productTableCell);
        leftCell.setPadding(10);
        leftCell.setBorder(0);
        table.addCell(leftCell);

        PdfPCell rightCell = new PdfPCell(productTableCell);
        rightCell.setPadding(10);
        rightCell.setBorder(0);
        table.addCell(rightCell);

    }

    private static PdfPTable generateProductCell(Image img) {
        PdfPTable productTableCell = new PdfPTable(1);

        generateDiscountHeader(productTableCell);

        Font productNameFont = new Font(Font.FontFamily.TIMES_ROMAN, 15.0f, Font.BOLD, BaseColor.BLACK);
        Font emptyLineFont = new Font(Font.FontFamily.TIMES_ROMAN, 5.0f, Font.BOLD, BaseColor.BLACK);

        BaseColor priceColour = new BaseColor(1, 165, 161);
        Font productPriceFont = new Font(Font.FontFamily.TIMES_ROMAN, 15.0f, Font.BOLD, priceColour);
        Font productSmallPriceFont = new Font(Font.FontFamily.TIMES_ROMAN, 10.0f, Font.STRIKETHRU, priceColour);

        PdfPCell imageCell = new PdfPCell(img);
        imageCell.setBorder(0);
        imageCell.setPadding(10);
        imageCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        productTableCell.addCell(imageCell);

        Anchor anchor = new Anchor("EXEMPLU DENUMIRE PRODUS", productNameFont);
        anchor.setReference("https://sodent.ro/produse-cabinet-8297/alustat-10-ml-gel-hemostatic");

        PdfPCell productNameCell = new PdfPCell(anchor);
        productNameCell.setBorder(0);
        productNameCell.setHorizontalAlignment(Element.ALIGN_LEFT);
        productTableCell.addCell(productNameCell);

        PdfPCell emptyCell1 = new PdfPCell(new Phrase("CONTINUARE DENUMIRE PRODUS", productNameFont));
        emptyCell1.setBorder(0);
        emptyCell1.setHorizontalAlignment(Element.ALIGN_LEFT);
        productTableCell.addCell(emptyCell1);

        PdfPCell emptyCell2 = new PdfPCell(new Phrase(" ", emptyLineFont));
        emptyCell2.setBorder(0);
        emptyCell2.setHorizontalAlignment(Element.ALIGN_LEFT);
        productTableCell.addCell(emptyCell2);

        PdfPCell productOldPrice = new PdfPCell(new Phrase("378.99 Lei", productSmallPriceFont));
        productOldPrice.setBorder(0);
        productOldPrice.setHorizontalAlignment(Element.ALIGN_LEFT);
        productTableCell.addCell(productOldPrice);

        PdfPCell productPriceCell = new PdfPCell(new Phrase(" 315.99 Lei", productPriceFont));
        productPriceCell.setBorder(0);
        productPriceCell.setPadding(-1.0f);
        productPriceCell.setHorizontalAlignment(Element.ALIGN_LEFT);
        productTableCell.addCell(productPriceCell);
        return productTableCell;
    }

    private static void generateDiscountHeader(PdfPTable productTableCell) {

        Font discountFont = new Font(Font.FontFamily.TIMES_ROMAN, 12.0f, Font.NORMAL, BaseColor.WHITE);

        PdfPTable discountBorderTable = new PdfPTable(3);
        PdfPCell emptyCell1 = new PdfPCell(new Phrase(" "));
        emptyCell1.setBorder(0);
        emptyCell1.setHorizontalAlignment(Element.ALIGN_CENTER);

        PdfPCell emptyCell2 = new PdfPCell(new Phrase(" "));
        emptyCell2.setBorder(0);
        emptyCell2.setHorizontalAlignment(Element.ALIGN_CENTER);

        PdfPTable discountTable = new PdfPTable(1);
        discountTable.addCell(emptyCell1);
        PdfPCell discountCellRow1 = new PdfPCell(new Phrase("X 60 BUC", discountFont));
        discountCellRow1.setBorder(0);
        discountCellRow1.setHorizontalAlignment(Element.ALIGN_CENTER);
        discountTable.addCell(discountCellRow1);

        PdfPCell discountCellRow2 = new PdfPCell(new Phrase("-15%", discountFont));
        discountCellRow2.setBorder(0);
        discountCellRow2.setPadding(-2.0f);
        discountCellRow2.setHorizontalAlignment(Element.ALIGN_CENTER);
        discountTable.addCell(discountCellRow2);

        PdfPCell discountCell = new PdfPCell(discountTable);
        discountCell.setBorder(0);
        discountCell.setHorizontalAlignment(Element.ALIGN_LEFT);

        discountBorderTable.addCell(emptyCell1);
        discountBorderTable.addCell(emptyCell2);
        discountBorderTable.addCell(discountCell);

        PdfPCell discountBorderCell = new PdfPCell(discountBorderTable);
        discountBorderCell.setBorder(0);

        productTableCell.addCell(discountBorderCell);

    }

    private static void addEmptyLine(Paragraph paragraph) {
        for (int i = 0; i < 2; i++) {
            paragraph.add(new Paragraph(" "));
        }
    }
}

class PDFBackground extends PdfPageEventHelper {

    @Override
    public void onEndPage(PdfWriter writer, Document document) {
        Image background;
        try {
            background = Image.getInstance("background.PNG");
        } catch (BadElementException | IOException e) {
            throw new RuntimeException(e);
        }
        // This scales the image to the page,
        // use the image's width & height if you don't want to scale.
        float width = document.getPageSize().getWidth();
        float height = document.getPageSize().getHeight();
        try {
            writer.getDirectContentUnder()
                    .addImage(background, width, 0, 0, height, 0, 0);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }
    }

}