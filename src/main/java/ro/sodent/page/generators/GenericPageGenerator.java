package ro.sodent.page.generators;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import ro.sodent.data.producer.DataProducer;

import java.io.IOException;
import java.util.List;

public interface GenericPageGenerator {

    public List<PDPage> generatePdf(PDDocument document, int numberOfPages, DataProducer producer) throws IOException;
}
