package ro.sodent.data.producer;

import ro.sodent.constants.PdfConstants;

import java.io.File;
import java.util.LinkedList;

public class CoverImagePathProducer implements GenericProducer {

    private static final LinkedList<String> coverImagePaths = new LinkedList<>();

    public CoverImagePathProducer() {
        init();
    }

    @Override
    public void init() {
        String executionPath = System.getProperty("user.dir") + "/cover_images/";
        File folder = new File(executionPath);
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            for (File file : files) {
                coverImagePaths.add(file.getAbsolutePath());
            }
        } else {
            System.out.println("Nu se pot incarca imaginile pentru brand-uri: " + executionPath);
        }
    }

    public String retrieveCoverImage() {
        if (coverImagePaths.size() > 0) {
            return coverImagePaths.pop();
        } else {
            return null;
        }
    }
}