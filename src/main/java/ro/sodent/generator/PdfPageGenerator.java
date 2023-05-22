package ro.sodent.generator;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.configuration.PageNumbersFactory;
import ro.sodent.configuration.PageTypeFactory;
import ro.sodent.constants.PageType;
import ro.sodent.data.DataProducer;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static ro.sodent.constants.PdfConstants.HEADER_FOOTER_HEIGHT;

public class PdfPageGenerator {

    private final DataProducer dataProducer;
    private final Map<PageType, Integer> pagesConfiguration;

    public PdfPageGenerator(DataProducer dataProducer, Map<PageType, Integer> pagesConfiguration) {
        this.dataProducer = dataProducer;
        this.pagesConfiguration = pagesConfiguration;
    }

    public List<PDPage> generatePdfPages(PDDocument document) throws IOException {

        if (!validateDataProducer()) {
            System.out.println("Nu sunt suficiente produse pentru generarea PDF-ului!!!");
            return null;
        }

        // Create new PDF document
        PageTypeFactory pageGeneratorFactory = new PageTypeFactory();
        List<PDPage> pages = new ArrayList<>();
        for (Map.Entry<PageType, Integer> configSettings : pagesConfiguration.entrySet()) {

            PageType configNumber = configSettings.getKey();
            Integer configPages = configSettings.getValue();

            GenericPageGenerator pageGenerator = pageGeneratorFactory.getContentType(configNumber);
            pages.addAll(pageGenerator.generatePdf(document, configPages, dataProducer));

        }

        for (PDPage page : pages) {
            PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.APPEND, false);
            PDFUtils.writePageNumber(contentStream, HEADER_FOOTER_HEIGHT, String.valueOf(pages.indexOf(page) + 1), page.getMediaBox().getWidth());
            contentStream.close();
        }

        return pages;
    }

    private boolean validateDataProducer() {

        int simpleProducts = dataProducer.simpleProductSize();
        int characteristicsProducts = dataProducer.characteristicsProductSize();
        int pairProducts = dataProducer.pairProductSize();

        PageNumbersFactory pageTypeFactory = new PageNumbersFactory();
        for (Map.Entry<PageType, Integer> configSettings : pagesConfiguration.entrySet()) {

            PageType type = configSettings.getKey();
            Integer configPages = configSettings.getValue();
            if (PageType.PAGINA_C == type || PageType.PAGINA_D == type) {
                int requiredProducts = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type);
                characteristicsProducts -= requiredProducts ;
            } else if (PageType.PAGINA_E == type) {
                int requiredPairs = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type) / 2;
                int requiredProducts = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type) / 2;
                pairProducts -= requiredPairs;
                simpleProducts -= requiredProducts;
            } else {
                int requiredProducts = configPages * pageTypeFactory.getNumberOfProductsPerConfiguration(type);
                simpleProducts -= requiredProducts;
            }
        }

        return simpleProducts >= 0 && characteristicsProducts >= 0 && pairProducts >= 0;
    }
}
