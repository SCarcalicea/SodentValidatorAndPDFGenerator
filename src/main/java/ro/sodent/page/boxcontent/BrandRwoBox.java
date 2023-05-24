package ro.sodent.page.boxcontent;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.data.producer.BrandImagePathProducer;
import ro.sodent.data.producer.GenericProducer;

import java.io.IOException;

public class BrandRwoBox extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private String imagePath;

    BrandImagePathProducer imagePathProducer;

    public BrandRwoBox(PDDocument document, PDPageContentStream content, GenericProducer imagePathProducer) {
        this.document = document;
        this.content = content;
        this.imagePathProducer = (BrandImagePathProducer) imagePathProducer;
        imagePath = this.imagePathProducer.retrieveBrandPath();
    }
    @Override
    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        centeredBrand(document, content, imagePath, x, y, width, height);
    }

    @Override
    public void requestItem() {
        imagePath = imagePathProducer.retrieveBrandPath();
    }

    public boolean hasItemsForOneMorePage() {
        return this.imagePathProducer.hasItemsForAnotherPage();
    }
}
