package ro.sodent.page.generators;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.page.factories.PageNumbersFactory;
import ro.sodent.page.factories.PageTypeFactory;
import ro.sodent.constants.PageType;
import ro.sodent.data.producer.DataProducer;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;
import java.util.*;

import static ro.sodent.constants.PdfConstants.HEADER_FOOTER_HEIGHT;

public class PdfPageGenerator {

    private final DataProducer dataProducer;
    private final Map<PageType, Integer> pagesConfiguration;

    public PdfPageGenerator(DataProducer dataProducer, Map<PageType, Integer> pagesConfiguration) {
        this.dataProducer = dataProducer;
        this.pagesConfiguration = pagesConfiguration;
    }

    public List<PDPage> generatePdfPages(PDDocument document, Map<String, String> orderOfPrinting) throws IOException {

        if (!validateDataProducer()) {
            System.out.println("Nu sunt suficiente produse pentru generarea PDF-ului!!!");
            return null;
        }

        // Create new PDF document
        PageTypeFactory pageGeneratorFactory = new PageTypeFactory();
        List<PDPage> pages = new ArrayList<>();
        List<PDPage> brandsPages = new ArrayList<>();
        List<PDPage> coverPages = new ArrayList<>();

        if (orderOfPrinting != null && !orderOfPrinting.isEmpty()) {
            for (Map.Entry<String, String> pageType : orderOfPrinting.entrySet()) {
                generatePageContentBasedOnType(document, pageGeneratorFactory, pages, brandsPages, coverPages, PageType.valueOf(pageType.getValue()));
            }
        } else {
            for (PageType pageTypes : PageType.values()) {
                generatePageContentBasedOnType(document, pageGeneratorFactory, pages, brandsPages, coverPages, pageTypes);
            }
        }

        for (PDPage page : pages) {
            PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, false);
            PDFUtils.writePageNumber(contentStream, HEADER_FOOTER_HEIGHT, String.valueOf(pages.indexOf(page) + 1), page.getMediaBox().getWidth());
            contentStream.close();
        }

        pages.addAll(brandsPages);

        return pages;
    }

    private void generatePageContentBasedOnType(PDDocument document, PageTypeFactory pageGeneratorFactory, List<PDPage> pages, List<PDPage> brandsPages, List<PDPage> coverPages, PageType pageTypes) throws IOException {
        Integer configPages = pagesConfiguration.get(pageTypes);
        GenericPageGenerator pageGenerator = pageGeneratorFactory.getContentType(pageTypes);
        if (pageTypes.equals(PageType.BRANDS)) {
            brandsPages.addAll(pageGenerator.generatePdf(document, configPages, dataProducer));
        } else if (pageTypes.equals(PageType.COVERS)){
            coverPages.addAll(pageGenerator.generatePdf(document, configPages, dataProducer));
        } else {
            pages.addAll(pageGenerator.generatePdf(document, configPages, dataProducer));
        }
    }

    private boolean validateDataProducer() {

        int simpleProducts = dataProducer.simpleProductSize();
        int characteristicsProducts = dataProducer.characteristicsProductSize();
        int pairProducts = dataProducer.pairProductSize();
        int complexProducts = dataProducer.complexProductSize();

        PageNumbersFactory pageTypeFactory = new PageNumbersFactory();
        for (Map.Entry<PageType, Integer> configSettings : pagesConfiguration.entrySet()) {

            PageType type = configSettings.getKey();
            Integer configPages = configSettings.getValue();
            if (PageType.PAGINA_B == type || PageType.PAGINA_A == type) { // Characteristics validation
                int requiredProducts = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type);
                characteristicsProducts -= requiredProducts ;
            } else if (PageType.PAGINA_D == type) { // Paired + simple validation
                int requiredPairs = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type) / 2;
                int requiredProducts = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type) / 2;
                pairProducts -= requiredPairs;
                simpleProducts -= requiredProducts;
            } else if (PageType.PAGINA_C == type) { // Complex validation
                int requiredComplexProducts = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type) /2 - 1;
                int requiredProducts = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type) / 2 + 1;
                complexProducts -= requiredComplexProducts;
                simpleProducts -= requiredProducts;
            } else { // Simple validation
                int requiredProducts = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type);
                simpleProducts -= requiredProducts;
            }
        }

        return simpleProducts >= 0 && characteristicsProducts >= 0 && pairProducts >= 0 && complexProducts >= 0;
    }
}
