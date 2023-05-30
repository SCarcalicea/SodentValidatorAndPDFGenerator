package ro.sodent.page.boxcontent;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.data.producer.CoverImagePathProducer;
import ro.sodent.data.producer.GenericProducer;

import java.io.IOException;

public class CoverRwoBox extends GenericContentType {

    private final PDDocument document;
    private final PDPageContentStream content;
    private String imagePath;
    private final CoverImagePathProducer imagePathProducer;

    public CoverRwoBox(PDDocument document, PDPageContentStream content, GenericProducer imagePathProducer) {
        this.document = document;
        this.content = content;
        this.imagePathProducer = (CoverImagePathProducer) imagePathProducer;
    }
    @Override
    public void generateContentBox(float x, float y, float width, float height) throws IOException {
        insertCoverImage(document, content, imagePath, x, y, width, height);
    }

    @Override
    public void requestItem() {
        this.imagePath = imagePathProducer.retrieveCoverImage();
    }
}