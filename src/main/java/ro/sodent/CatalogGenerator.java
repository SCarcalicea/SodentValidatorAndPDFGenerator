package ro.sodent;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import ro.sodent.constants.PageType;
import ro.sodent.data.producer.DataProducer;
import ro.sodent.data.extractor.PdfDataExtractor;
import ro.sodent.page.generators.PdfPageGenerator;
import ro.sodent.testpage.NewModelTestClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class CatalogGenerator {

    public static void main(String [] args) throws IOException {

        NewModelTestClass.generatePdf();

//        Map<PageType, Integer> configs = StartUpConfigs.configureAndConfirm();
//        PdfPageGenerator generator = new PdfPageGenerator(new DataProducer(), configs);
//        PDDocument document = new PDDocument();
//        List<PDPage> generatedPages = generator.generatePdfPages(document, loadProperties());
//
//        if (generatedPages != null) {
//            // Save document to file
//            document.save("CatalogSodent.pdf");
//
//            // Close document
//            document.close();
//        }
//
//        PdfDataExtractor.deleteJpgFiles();
    }

    public static Map<String, String> loadProperties() {
        Properties properties = new Properties();
        try {
            FileInputStream fileInputStream = new FileInputStream("configuration.properties");
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            System.out.println("Fisier-ul de proprietati nu se poate incarca!!!");
        }

        Map<String, String> hashMap = new HashMap<>();
        if (!properties.isEmpty()) {
            for (String propertyName : properties.stringPropertyNames()) {
                String propertyValue = properties.getProperty(propertyName);
                hashMap.put(propertyName, propertyValue);
            }
        }

        return hashMap;

    }
}