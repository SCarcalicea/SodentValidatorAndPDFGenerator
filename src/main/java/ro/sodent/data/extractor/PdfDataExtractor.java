package ro.sodent.data.extractor;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import ro.sodent.constants.ConnectionDetails;
import ro.sodent.constants.Links;
import ro.sodent.data.model.PdfProduct;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.*;

public class PdfDataExtractor {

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
        List<String> nameLines = List.of(productName);
        String newPrice = item.select("div.pret").text();
        String oldPrice = item.select("div.pretv").text();
        String imagePathUuid = extractImage(item.select("img").attr("data-src"));
        String productLink = item.select("a[href]").get(0).attr("href");

        Document doc = Jsoup.connect(Links.HOST + spaceOrValue(productLink)).get();
        String descriere = doc.select("div.coloana2-produs").select("div.text").get(4).text();

        String producatorFull = doc.select("div.coloana2-produs").select("div.deascuns").select("div.text").get(0).text();
        String producator = producatorFull.substring(producatorFull.indexOf(":") + 1).trim();

        String promotieMaiMulteBucati = item.select("div.promotiic").text();
        String cantitate = "";
        String pretRedusBucata = "";
        String aiEconomisit = "";
        DecimalFormat decimalFormat = new DecimalFormat("#." + "0".repeat(2));
        if (!promotieMaiMulteBucati.isEmpty()) {
            try {
                discount = "0." + promotieMaiMulteBucati.substring(promotieMaiMulteBucati.indexOf("BUC") + 5, promotieMaiMulteBucati.length()-1).trim();
                cantitate = promotieMaiMulteBucati.substring(1, promotieMaiMulteBucati.indexOf("BUC")).trim();
                pretRedusBucata = String.valueOf(decimalFormat.format(Double.parseDouble(formatPrice(newPrice).trim()) * (1.0f  - Double.parseDouble(discount))));
                if (pretRedusBucata.contains(",")) {
                    pretRedusBucata = pretRedusBucata.replace(",", ".");
                }

                aiEconomisit =
                        String.valueOf(decimalFormat.format((Double.parseDouble(formatPrice(newPrice.trim())) - Double.parseDouble(formatPrice(pretRedusBucata.trim()))) * Double.parseDouble(cantitate)));
                discount = promotieMaiMulteBucati.substring(promotieMaiMulteBucati.indexOf("BUC") + 3).trim();
            } catch (Exception e) {
                System.out.println("Problema la calcularea pretului din produsele cu tabel jos");
                System.out.println("discount" + discount +
                        "|| cantitate" + cantitate +
                        "|| pretRedusBucata" + pretRedusBucata +
                        "|| newPrice" + newPrice +
                        "|| promotieMaiMulteBucati" + promotieMaiMulteBucati);
            }
        }

        // Characteristics must have an empty line between the title and actual characteristics
        // It has to be the first element in the DETALII panel
        Elements characteristicsElement = doc.select("div.umbra100").select("div.text");
        List<String> characteristicsList = new ArrayList<>();
        if (characteristicsElement.size() > 0) {

            int indexOfCharac = 0;
            Elements characteristicsChildren = characteristicsElement.get(0).children();
            for (Element el : characteristicsChildren) {
                if (el.text().equalsIgnoreCase("Caracteristici:-")) {
                    indexOfCharac = characteristicsChildren.indexOf(el);
                    break;
                }
            }

            if (characteristicsChildren.get(indexOfCharac).text().equalsIgnoreCase("Caracteristici:-")) {
                Elements caracteristici = characteristicsChildren.get(indexOfCharac+2).children();
                for (Element charac : caracteristici) {
                    if (!charac.text().isEmpty() && !charac.text().equalsIgnoreCase("Caracteristici:-")) {
                        characteristicsList.add(charac.text());
                    }
                }
            }
        }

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
                .discountPercentage(roundPercenatge(spaceOrValue(discount)))
                .productLink(Links.HOST + spaceOrValue(productLink))
                .imagePath(imagePathUuid)
                .brandImagePath(retrieveBrandImagePath(producator))
                .productNameLine1(spaceOrValue(nameLines.get(0)))
                .productNameLine2(spaceOrValue(nameLines.size() > 1 ? nameLines.get(1) : " "))
                .productDescLine1(descriere)
                .characteristics(characteristicsList)
                .strikeThroughPrice(roundPrice(formatPrice(spaceOrValue(oldPrice))))
                .fullPrice(roundPrice(formatPrice(spaceOrValue(newPrice))))
                .cantitate(cantitate)
                .pretRedusPerBuc(pretRedusBucata)
                .aiEconomisit(aiEconomisit)
                .build();
    }

    private static String spaceOrValue(String value) {
        return value.isEmpty() ? " " : value;
    }

    private static String extractImage(String link) throws IOException {

        String uuid = String.valueOf(UUID.randomUUID());
        String executionPath = System.getProperty("user.dir");
        String imageLocation = executionPath + "/images/" + uuid + ".jpg";

        //Open a URL Stream
        Connection.Response resultImageResponse = Jsoup.connect("https://sodent.ro/" + link)
                .ignoreContentType(true).execute();

        // output here
        FileOutputStream out = (new FileOutputStream(imageLocation));
        out.write(resultImageResponse.bodyAsBytes());  // resultImageResponse.body() is where the image's contents are.
        out.close();

        return imageLocation;
    }

    public static void deleteJpgFiles() {

        String executionPath = System.getProperty("user.dir");
        executionPath += "/images/";

        File folder = new File(executionPath);
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile() && file.getName().endsWith(".jpg")) {
                        file.delete();
                    }
                }
            }
        } else {
            System.out.println("Invalid folder path: " + executionPath);
        }
    }

    private static String retrieveBrandImagePath(String producator) {
        String executionPath = System.getProperty("user.dir");
        executionPath += "/producatori/";
        String imagePath = executionPath;

        File folder = new File(executionPath);
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile() && file.getName().toLowerCase().contains(producator.toLowerCase())) {
                        imagePath += file.getName();
                        break;
                    }
                }
            }
        } else {
            System.out.println("Nu se poate incarca imaginea pentru producatorul: " + producator);
        }

        return imagePath;
    }

    private static String formatPrice(String price) {
        if (price.toLowerCase().indexOf("LEI".toLowerCase()) > 0) {
            return price.substring(0, price.indexOf("LEI")).trim();
        }
        return price.trim();
    }

    private static String roundPrice(String price) {
        if (price.isEmpty()) {
            return price;
        }

        try {
            long roundedValue = Math.round(Double.parseDouble(price));
            return String.valueOf(roundedValue);
        } catch (Exception e) {
            System.out.println("Nu se poate rotunji pretul: " + price);
            return price;
        }
    }

    private static String roundPercenatge(String percentage) {
        if (percentage.isEmpty() || percentage.equalsIgnoreCase(" ")) {
            return percentage;
        }

        try {
            long roundedValue = Math.round(Double.parseDouble(percentage.substring(0, percentage.length() - 1).trim()));
            return roundedValue + "%";
        } catch (Exception e) {
            System.out.println("Nu se poate rotunji discount-ul: " + percentage);
            return percentage;
        }
    }
}
