package ro.sodent.engine;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import ro.sodent.constants.ConnectionDetails;
import ro.sodent.constants.Links;
import ro.sodent.datamodel.PdfProduct;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class PdfDataCollectorEngine {

    public static List<PdfProduct> collectDiscountedProducts() throws IOException {

        List<PdfProduct> products = new ArrayList<>();

        // Login
        Connection.Response res = Jsoup.connect(Links.LOGIN_MAIN)
                .data(ConnectionDetails.MAIN_CONNECTION_DETAILS)
                .method(org.jsoup.Connection.Method.POST)
                .execute();

        //Get coockies
        Map<String, String> loginCookies = res.cookies();
        loginCookies.put("UserAR", ConnectionDetails.FAVORITES_USER);

        //Navigate
        Document doc = Jsoup.connect(Links.FAVORITES_PAGE)
                .cookies(loginCookies)
                .get();

        if (doc != null) {
            Elements pages = doc.select("div.casuta-produs2");
            System.out.println(ConnectionDetails.CONNECTED);
                for (Element item : pages) {
                    PdfProduct product = buildProduct(item);
                    products.add(product);
                }
        } else {
            System.out.println(ConnectionDetails.NOT_CONNECTED);
        }

        return products;
    }

    private static PdfProduct buildProduct(Element item) throws IOException {
        String discount = item.select("div.promotii").text();
        String discountedItemCount = " ";
        String productName = item.select("div.titlu-produs").text();
        List<String> nameLines = splitString(productName);
        String newPrice = item.select("div.pret").text();
        String oldPrice = item.select("div.pretv").text();
        String imagePathUuid = extractImage(item.select("img").attr("data-src"));
        String productLink = item.select("a[href]").get(0).attr("href");

        if (discount.isEmpty()) {
            String discountText = item.select("div.promotiic").text();
            if (!discountText.isEmpty()) {
                int middle = discountText.lastIndexOf(" ");
                discountedItemCount = discountText.substring(0, middle - 3).trim();
                discount = discountText.substring(middle).trim();
            }
        }


        return PdfProduct.builder()
                .discountedItems(spaceOrValue(discountedItemCount))
                .discountPercentage(spaceOrValue(discount))
                .productLink(Links.HOST + spaceOrValue(productLink))
                .imagePath(imagePathUuid)
                .productNameLine1(spaceOrValue(nameLines.get(0)))
                .productNameLine2(spaceOrValue(nameLines.size() > 1 ? nameLines.get(1) : " "))
                .strikeThroughPrice(spaceOrValue(oldPrice))
                .fullPrice(spaceOrValue(newPrice))
                .build();
    }

    private static String spaceOrValue(String value) {
        return value.isEmpty() ? " " : value;
    }

    private static String extractImage(String link) throws IOException {

        String uuid = String.valueOf(UUID.randomUUID());
        String executionPath = System.getProperty("user.dir");
        System.out.print("Executing at =>"+executionPath.replace("\\", "/"));
        String imageLocation = executionPath + "\\" + uuid + ".jpg";

        //Open a URL Stream
        Connection.Response resultImageResponse = Jsoup.connect("https://sodent.ro/" + link)
                .ignoreContentType(true).execute();

        // output here
        FileOutputStream out = (new FileOutputStream(imageLocation));
        out.write(resultImageResponse.bodyAsBytes());  // resultImageResponse.body() is where the image's contents are.
        out.close();

        return imageLocation;
    }

    public static List<String> splitString(String input) {
        int numberOfCharactersPerRow = 25;
        if (input.length() <= numberOfCharactersPerRow) {
            return Collections.singletonList(input);
        } else {
            int splitIndex = input.substring(0, numberOfCharactersPerRow).lastIndexOf(' ');
            if (splitIndex == -1) {
                // If no space found, split at 22 characters
                splitIndex = numberOfCharactersPerRow - 1;
            }
            String firstLine = input.substring(0, splitIndex);
            String secondLine = input.substring(splitIndex).trim();
            if (secondLine.length() > numberOfCharactersPerRow) {
                secondLine = secondLine.substring(0, numberOfCharactersPerRow) + " ...";
            }
            return Arrays.asList(firstLine, secondLine);
        }
    }

    public static void deleteJpgFiles() {

        String executionPath = System.getProperty("user.dir");
        System.out.print("Executing at =>"+executionPath.replace("\\", "/"));

        File folder = new File(executionPath);
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile() && file.getName().endsWith(".jpg")) {
                        if (file.delete()) {
                            System.out.println("Deleted file: " + file.getAbsolutePath());
                        } else {
                            System.out.println("Failed to delete file: " + file.getAbsolutePath());
                        }
                    }
                }
            }
        } else {
            System.out.println("Invalid folder path: " + executionPath);
        }
    }
}
