package ro.sodent.utils;

import ro.sodent.constants.PageType;
import ro.sodent.datamodel.PdfProduct;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Utils {

    public static Map<String, List<PdfProduct>> moveProductsIntoGroups(List<PdfProduct> products) {
        Map<String, List<PdfProduct>> groupedProducts = new HashMap<>();

        List<String> consecutiveIntegers = IntStream.rangeClosed(1, 99)
                .boxed()
                .map(Object::toString)
                .collect(Collectors.toList());

        for(String group : consecutiveIntegers) {
            groupedProducts.putAll(products.stream()
                    .filter(prod -> prod.getProductDescLine1().startsWith("Grup" + group))
                    .collect(Collectors.groupingBy(prod -> prod.getProductDescLine1().substring(4, 5))));
        }

        List<PdfProduct> productsFromGroups = groupedProducts.values().stream()
                .flatMap(Collection::stream)
                .peek(product -> product.setProductDescLine1(product.getProductDescLine1().substring(6)))
                .collect(Collectors.toList());

        for(PdfProduct product : productsFromGroups) {
            products.remove(product);
        }
        return groupedProducts;
    }

    public static Map<PageType, Integer> configureAndConfirm() {

        Scanner scanner = new Scanner(System.in);
        System.out.println(System.lineSeparator());
        System.out.println(System.lineSeparator());
        System.out.println("Selecteaza numarul de pagini pentru fiecare configuratie.");
        System.out.println("!!! Daca doresti ca una din configuratii sa nu apara, atunci trebuie sa introduci 0 ca si numar de pagini. !!!");
        System.out.println("Introduceti numarul de pagini pentru configuratia 1 (Pagina A):");
        int pagesForConfig1 = scanner.nextInt();
        Map<PageType, Integer> configurations = new HashMap<>();
        configurations.put(PageType.PAGINA_A, pagesForConfig1);

        System.out.println("Introduceti numarul de pagini pentru configuratia 2 (Pagina B):");
        int pagesForConfig2 = scanner.nextInt();
        configurations.put(PageType.PAGINA_B, pagesForConfig2);

        System.out.println("Introduceti numarul de pagini pentru configuratia 3 (Pagina C):");
        int pagesForConfig3 = scanner.nextInt();
        configurations.put(PageType.PAGINA_C, pagesForConfig3);

        System.out.println("Introduceti numarul de pagini pentru configuratia 4 (Pagina D):");
        int pagesForConfig4 = scanner.nextInt();
        configurations.put(PageType.PAGINA_D, pagesForConfig4);

        System.out.println("Introduceti numarul de pagini pentru configuratia 5 (Pagina E):");
        int pagesForConfig5 = scanner.nextInt();
        configurations.put(PageType.PAGINA_E, pagesForConfig5);

        // Summary and confirmation
        System.out.print("Confirmati setarile pentru generarea catalogului" + System.lineSeparator());
        System.out.print("Configuratia 1  (Pagina A)  -> " + pagesForConfig1 + System.lineSeparator());
        System.out.print("Configuratia 2  (Pagina B)  -> " + pagesForConfig2 + System.lineSeparator());
        System.out.print("Configuratia 3  (Pagina C)  -> " + pagesForConfig3 + System.lineSeparator());
        System.out.print("Configuratia 4  (Pagina D)  -> " + pagesForConfig4 + System.lineSeparator());
        System.out.print("Configuratia 5  (Pagina E)  -> " + pagesForConfig5 + System.lineSeparator());
        System.out.println("!!! Configuratia ce are ca numar de pagini 0 nu va aparea in PDF-ul rezultat. !!!");
        System.out.println(System.lineSeparator());
        System.out.println("Pentru confirmare apasati (C), pentru anulare apasati (X) urmat de Enter.");
        String confirmation = scanner.nextLine();
        confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("x")) {
            System.exit(0);
        }

        return configurations;
    }

    /**
     * Method which handles image manipulation, resize (keep aspect ratio) and set white background.
     *
     * @param inputFilePath - image to be processed
     * @param width - final width of saved image after processing (0 for image width)
     * @param height - final height of saved image after processing (0 for image height)
     */
    public static void correctImage(String inputFilePath, int width, int height) {
        try {
            // Read the input image file into a BufferedImage
            BufferedImage inputImage = ImageIO.read(new File(inputFilePath));

            // Calculate the dimensions of the output image
            int outputWidth, outputHeight;
            double aspectRatio = (double) inputImage.getWidth() / (double) inputImage.getHeight();

            if (width == 0) {
                width = inputImage.getWidth();
            }

            if (height == 0) {
                height = inputImage.getHeight();
            }

            if (aspectRatio >= 1) {
                outputWidth = width;
                outputHeight = (int) Math.round(outputWidth / aspectRatio);
            } else {
                outputHeight = height;
                outputWidth = (int) Math.round(outputHeight * aspectRatio);
            }

            // Create a new BufferedImage for the output image with a white background
            BufferedImage outputImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = outputImage.createGraphics();
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);

            // Resize the input image and draw it onto the output image
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g.drawImage(inputImage, (width - outputWidth) / 2, (height - outputHeight) / 2, outputWidth, outputHeight, null);
            g.dispose();

            // Write the output image to a file
            String outputFilePath = "output.png";
            ImageIO.write(outputImage, "png", new File(outputFilePath));

            System.out.println("Image saved to " + outputFilePath);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void resizeTransparentPng(String imageFilePath, double resizePercent) throws IOException {
        String resizedFilePath = "resized.png";

        // Load the original image
        BufferedImage originalImage = ImageIO.read(new File(imageFilePath));

        // Calculate the new width and height based on the resize percentage
        int newWidth = (int) (originalImage.getWidth() * resizePercent / 100);
        int newHeight = (int) (originalImage.getHeight() * resizePercent / 100);

        // Create a new image with the calculated dimensions and a transparent background
        BufferedImage resizedImage = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_ARGB);

        // Scale the original image to the new dimensions while maintaining its aspect ratio
        Graphics2D g2d = resizedImage.createGraphics();
        g2d.drawImage(originalImage, 0, 0, newWidth, newHeight, null);
        g2d.dispose();

        // Write the resized image to a file
        ImageIO.write(resizedImage, "png", new File(resizedFilePath));
    }
}