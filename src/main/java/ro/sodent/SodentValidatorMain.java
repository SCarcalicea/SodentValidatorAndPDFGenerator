//package ro.sodent;
//
//import org.jsoup.Connection;
//import org.jsoup.Jsoup;
//import org.jsoup.nodes.Document;
//import org.jsoup.nodes.Element;
//import org.jsoup.select.Elements;
//import ro.sodent.constants.Links;
//import ro.sodent.constants.ConnectionDetails;
//import ro.sodent.datamodel.Product;
//import ro.sodent.datamodel.ProductVariants;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
//public class SodentValidatorMain {
//    public static void main(String[] args) throws IOException {
//
//        List<Product> products = new ArrayList<>();
//        int counter = 0;
//
//        // Login
//        Connection.Response res = Jsoup.connect(Links.LOGIN_ADMIN)
//                .data(ConnectionDetails.CONNECTION_DETAILS)
//                .method(org.jsoup.Connection.Method.POST)
//                .execute();
//
//        //Get coockies
//        Map<String, String> loginCookies = res.cookies();
//
//        //Navigate
//        Document doc = Jsoup.connect(Links.SEARCH_PAGES)
//                .cookies(loginCookies)
//                .get();
//
//        if (doc != null) {
//            Elements pages = doc.select("div.box");
//            int numberOfPages = Integer.parseInt(pages.get(3).text());
//            System.out.println(ConnectionDetails.CONNECTED);
//            System.out.println("Incepe procesarea, durata estimata intre 5 si 10 minute");
//
//            for (int i = 1; i <= numberOfPages; i++) {
//                Document page = Jsoup.connect(Links.RESULT_PAGE + i)
//                        .cookies(loginCookies)
//                        .get();
//
//                Elements ulHtml = page.select("ul.lista");
//                Elements items = ulHtml.get(0).children();
//                for (Element item : items) {
//
//                    Element pageDetails = item.select("div.paginadrag").get(0);
//                    Elements p30Html = pageDetails.select("div.p30");
//                    Elements p15Html = pageDetails.select("div.p15");
//                    String title = extractValue(0, p30Html);
//
//                    Product product = Product.builder()
//                            .title(extractValue(0, p30Html))
//                            .keywords(extractValue(1, p30Html))
//                            .link(extractValue(2, p30Html))
//                            .description(extractValue(3, p30Html))
//                            .category(p30Html.get(4).child(1).children().select("option[selected]").get(0).text())
//                            .brand(p15Html.get(0).children().get(2).children().select("option[selected]").get(0).text())
//                            .variations(extractVariants(title, loginCookies))
//                            .build();
//
//                    products.add(product);
//                    counter++;
//                }
//                System.out.println("Pagini ramase " + (numberOfPages - i) + ", produse neprocesate " + (numberOfPages * 20 - counter));
//            }
//        } else {
//            System.out.println(ConnectionDetails.NOT_CONNECTED);
//        }
//
//        System.out.println("Am terminat procesarea, total produse " + products.size());
//
//    }
//
//    private static String extractValue(int i, Elements elements) {
//        return elements.get(i).child(1).attr("value");
//    }
//
//    private static String extractValueForVariants(int i, Elements elements) {
//        return elements.get(i).child(0).attr("value");
//    }
//
//    private static List<ProductVariants> extractVariants(String productTitle, Map<String, String> loginCookies) throws IOException {
//        List<ProductVariants> productVariants = new ArrayList<>();
//        Document page = Jsoup.connect(Links.VARIANTS_PAGE_1 + productTitle.replace(" ", "+") + Links.VARIANTS_PAGE_2)
//                .cookies(loginCookies)
//                .get();
//
//        Elements items = page.select("ul.text").get(0).children();
//
//        for (Element item : items) {
//
//            if (item.attr("id").equals("item-1")) {
//                continue;
//            }
//
//            Elements stockAndPrice = item.select("div.p10");
//            ProductVariants variation = ProductVariants.builder()
//                    .ean(item.select("div.p15").text())
//                    .variantNam(item.select("div.p30").text())
//                    .numberOfItems(extractValueForVariants(0, stockAndPrice))
//                    .price(extractValueForVariants(1, stockAndPrice))
//                    .oldPrice(extractValueForVariants(2, stockAndPrice))
//                    .build();
//            productVariants.add(variation);
//        }
//
//        return productVariants;
//    }
//}