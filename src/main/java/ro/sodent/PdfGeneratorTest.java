package ro.sodent;

import ro.sodent.configuration.TenProductsPage;
import ro.sodent.configuration.ThreeProductsPage;
import ro.sodent.configuration.TwelveProductsPage;
import ro.sodent.configuration.TwoProductsPage;

import java.io.IOException;

public class PdfGeneratorTest {

    public static void main(String [] args) throws IOException {

//        List<String> configs = Utils.configureAndConfirm();
//        List<PdfProduct> products = PdfDataCollectorEngine.collectDiscountedProducts();
//        Map<String, List<PdfProduct>> groupedProducts = Utils.moveProductsIntoGroups(products);
//
//        System.out.println(System.lineSeparator());
//        System.out.println("Products loaded: " + products.size());
//        System.out.println("Grouped products: " + groupedProducts.size());

//        TwoProductsPage.generatePdf();
        ThreeProductsPage.generatePdf();
//        FourProductsPage.generatePdf();
//        TenProductsPage.generatePdf();
//        TwelveProductsPage.generatePdf();


//        Document document = new Document(PageSize.A4);
//        LocalDate today = LocalDate.now();
//        PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream("Promotii " + today + " .pdf"));
//        writer.setPageEvent(new PDFBackground());
//        document.open();
//
//        List<List<PdfProduct>> productsPages = splitListIntoPages(products);
//        for (List<PdfProduct> productsPage : productsPages) {
//            generatePage(document, productsPage);
//        }
//
//        document.close();
//        PdfDataCollectorEngine.deleteJpgFiles();

    }

//    private static void generatePage(Document document, List<PdfProduct> pdfProducts) throws DocumentException, IOException {
//        // Page 1
//        // Create table
//        PdfPTable page1Table = new PdfPTable(2);
//        page1Table.setWidthPercentage(110);
//
//        // Make room for header
//        Paragraph beginningParagraph = new Paragraph();
//        addEmptyLine(beginningParagraph);
//        addEmptyLine(beginningParagraph);
//
//        // Create table rows
//        addCustomRows(page1Table, Arrays.asList(pdfProducts.get(0), pdfProducts.get(1)));
//        addCustomRows(page1Table, Arrays.asList(pdfProducts.get(2), pdfProducts.get(3)));
//
//        // Emd the page
//        Paragraph endingParagraph = new Paragraph();
//        addEmptyLine(endingParagraph);
//
//        // Save
//        document.add(beginningParagraph);
//        document.add(page1Table);
//        document.add(endingParagraph);
//    }
//
//    private static void addCustomRows(PdfPTable table, List<PdfProduct> pdfProduct) throws BadElementException, IOException {
//
//        PdfPTable productTableCellLeft = generateProductCell(pdfProduct.get(0));
//        PdfPTable productTableCellRight = generateProductCell(pdfProduct.get(1));
//
//        PdfPCell leftCell = new PdfPCell(productTableCellLeft);
//        leftCell.setPadding(10);
//        leftCell.setBorder(0);
//        table.addCell(leftCell);
//
//        PdfPCell rightCell = new PdfPCell(productTableCellRight);
//        rightCell.setPadding(10);
//        rightCell.setBorder(0);
//        table.addCell(rightCell);
//
//    }
//
//    private static PdfPTable generateProductCell(PdfProduct pdfProduct) throws BadElementException, IOException {
//
//        Path path = Paths.get(pdfProduct.getImagePath());
//        Image img = Image.getInstance(path.toAbsolutePath().toString());
//        Rectangle imageSize = new Rectangle(192.5F, 192.5F);
//        img.scaleAbsolute(imageSize);
//
//        PdfPTable productTableCell = new PdfPTable(1);
//
//        generateDiscountHeader(productTableCell, pdfProduct);
//
//        Font productNameFont = new Font(Font.FontFamily.TIMES_ROMAN, 16.0f, Font.BOLD, BaseColor.BLACK);
//        Font emptyLineFont = new Font(Font.FontFamily.TIMES_ROMAN, 5.0f, Font.BOLD, BaseColor.BLACK);
//
//        BaseColor priceColour = new BaseColor(1, 165, 161);
//        Font productPriceFont = new Font(Font.FontFamily.TIMES_ROMAN, 15.0f, Font.BOLD, priceColour);
//        Font productSmallPriceFont = new Font(Font.FontFamily.TIMES_ROMAN, 10.0f, Font.STRIKETHRU, priceColour);
//
//        PdfPCell imageCell = new PdfPCell(img);
//        imageCell.setBorder(0);
//        imageCell.setPadding(10);
//        imageCell.setHorizontalAlignment(Element.ALIGN_CENTER);
//        productTableCell.addCell(imageCell);
//
//        Anchor anchor = new Anchor(pdfProduct.getProductNameLine1(), productNameFont);
//        anchor.setReference(pdfProduct.getProductLink());
//
//        PdfPCell productNameCell = new PdfPCell(anchor);
//        productNameCell.setBorder(0);
//        productNameCell.setHorizontalAlignment(Element.ALIGN_LEFT);
//        productTableCell.addCell(productNameCell);
//
//        PdfPCell emptyCell1 = new PdfPCell(new Phrase(pdfProduct.getProductNameLine2(), productNameFont));
//        emptyCell1.setBorder(0);
//        emptyCell1.setHorizontalAlignment(Element.ALIGN_LEFT);
//        productTableCell.addCell(emptyCell1);
//
//        PdfPCell emptyCell2 = new PdfPCell(new Phrase(" ", emptyLineFont));
//        emptyCell2.setBorder(0);
//        emptyCell2.setHorizontalAlignment(Element.ALIGN_LEFT);
//        productTableCell.addCell(emptyCell2);
//
//        PdfPCell productOldPrice = new PdfPCell(new Phrase(pdfProduct.getStrikeThroughPrice(), productSmallPriceFont));
//        productOldPrice.setBorder(0);
//        productOldPrice.setHorizontalAlignment(Element.ALIGN_LEFT);
//        productTableCell.addCell(productOldPrice);
//
//        PdfPCell productPriceCell = new PdfPCell(new Phrase(pdfProduct.getFullPrice(), productPriceFont));
//        productPriceCell.setBorder(0);
//        productPriceCell.setPadding(-1.0f);
//        productPriceCell.setHorizontalAlignment(Element.ALIGN_LEFT);
//        productTableCell.addCell(productPriceCell);
//        return productTableCell;
//    }
//
//    private static void generateDiscountHeader(PdfPTable productTableCell, PdfProduct pdfProduct) {
//
//        Font discountFont1 = new Font(Font.FontFamily.TIMES_ROMAN, 18.0f, Font.BOLD, BaseColor.RED);
//        Font discountFont2 = new Font(Font.FontFamily.TIMES_ROMAN, 8.0f, Font.BOLD, BaseColor.RED);
//
//        PdfPTable discountBorderTable = new PdfPTable(3);
//        PdfPCell emptyCell1 = new PdfPCell(new Phrase(" "));
//        emptyCell1.setBorder(0);
//        emptyCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//        PdfPCell emptyCell2 = new PdfPCell(new Phrase(" "));
//        emptyCell2.setBorder(0);
//        emptyCell2.setHorizontalAlignment(Element.ALIGN_CENTER);
//
//        PdfPTable discountTable = new PdfPTable(1);
//        discountTable.addCell(emptyCell1);
//        PdfPCell discountCellRow1 = new PdfPCell(new Phrase(pdfProduct.getDiscountedItems(), discountFont2));
//        discountCellRow1.setBorder(0);
//        discountCellRow1.setHorizontalAlignment(Element.ALIGN_CENTER);
//        discountTable.addCell(discountCellRow1);
//
//        PdfPCell discountCellRow2 = new PdfPCell(new Phrase(pdfProduct.getDiscountPercentage(), discountFont1));
//        discountCellRow2.setBorder(0);
//        discountCellRow2.setPadding(-2.0f);
//        discountCellRow2.setHorizontalAlignment(Element.ALIGN_CENTER);
//        discountTable.addCell(discountCellRow2);
//
//        PdfPCell discountCell = new PdfPCell(discountTable);
//        discountCell.setBorder(0);
//        discountCell.setHorizontalAlignment(Element.ALIGN_LEFT);
//
//        discountBorderTable.addCell(emptyCell1);
//        discountBorderTable.addCell(emptyCell2);
//        discountBorderTable.addCell(discountCell);
//
//        PdfPCell discountBorderCell = new PdfPCell(discountBorderTable);
//        discountBorderCell.setBorder(0);
//
//        productTableCell.addCell(discountBorderCell);
//
//    }
//
//    private static void addEmptyLine(Paragraph paragraph) {
//        for (int i = 0; i < 1; i++) {
//            paragraph.add(new Paragraph("  "));
//        }
//    }
//
//    private static List<List<PdfProduct>> splitListIntoPages(List<PdfProduct> products) {
//        List<List<PdfProduct>> outputList = new ArrayList<>();
//        int size = products.size();
//        if (size % 4 != 0) {
//            System.out.println("Input list size is not even. The last element will be ignored.");
//            size = size - (size % 4);
//        }
//
//        for (int i = 0; i < size; i += 4) {
//            List<PdfProduct> pair = new ArrayList<>();
//            pair.add(products.get(i));
//            pair.add(products.get(i + 1));
//            pair.add(products.get(i + 2));
//            pair.add(products.get(i + 3));
//            outputList.add(pair);
//        }
//
//        return outputList;
//    }
//}
//
//class PDFBackground extends PdfPageEventHelper {
//
//    @Override
//    public void onEndPage(PdfWriter writer, Document document) {
//        Image background;
//        try {
////            background = Image.getInstance("background.PNG");
//            background = Image.getInstance("background_simple.PNG");
//        } catch (BadElementException | IOException e) {
//            throw new RuntimeException(e);
//        }
//        // This scales the image to the page,
//        // use the image's width & height if you don't want to scale.
//        float width = document.getPageSize().getWidth();
//        float height = document.getPageSize().getHeight();
//        try {
//            writer.getDirectContentUnder()
//                    .addImage(background, width, 0, 0, height, 0, 0);
//        } catch (DocumentException e) {
//            throw new RuntimeException(e);
//        }
//    }

}