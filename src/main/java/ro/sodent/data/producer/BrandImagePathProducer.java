package ro.sodent.data.producer;

import ro.sodent.constants.PdfConstants;

import java.io.File;
import java.util.Comparator;
import java.util.LinkedList;

public class BrandImagePathProducer implements GenericProducer {

    private static final LinkedList<String> brandImagePaths = new LinkedList<>();

    public BrandImagePathProducer() {
        init();
    }

    @Override
    public void init() {
        String executionPath = System.getProperty("user.dir") + "/brand_images/";
        File folder = new File(executionPath);
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            for (File file : files) {
                brandImagePaths.add(file.getAbsolutePath());
            }
            brandImagePaths.sort(Comparator.reverseOrder());
        } else {
            System.out.println("Nu se pot incarca imaginile pentru brand-uri: " + executionPath);
        }
    }

    public String retrieveBrandPath() {
        return brandImagePaths.pop();
    }

    public boolean hasItemsForAnotherPage() {
        return brandImagePaths.size() > PdfConstants.BRAND_IMAGES_PER_PAGE;
    }
}
