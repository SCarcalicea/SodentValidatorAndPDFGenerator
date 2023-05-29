package ro.sodent.data.producer;

import ro.sodent.data.model.PdfProduct;
import ro.sodent.data.extractor.PdfDataExtractor;
import ro.sodent.utils.ProductGroupingUtil;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class DataProducer implements GenericProducer {

    private static final LinkedList<PdfProduct> simpleProducts = new LinkedList<>();
    private static final List<PdfProduct> dummyProductList = new ArrayList<>();
    private static final LinkedList<ProductPair> combinedProducts = new LinkedList<>();
    private static final LinkedList<PdfProduct> characteristicsProducts = new LinkedList<>();

    private static final LinkedList<PdfProduct> complexDiscountedProducts = new LinkedList<>();

    public DataProducer() throws IOException {
        init();
    }

    public void init() throws IOException {
        List<PdfProduct> products = PdfDataExtractor.collectDiscountedProducts();
        Map<String, List<PdfProduct>> groupedProducts = ProductGroupingUtil.moveProductsIntoGroups(products);
        simpleProducts.addAll(products);

        removeInvalidProducts();

        List<PdfProduct> complexDiscounted = simpleProducts.stream()
                .filter(product -> !product.getCantitate().isEmpty())
                .collect(Collectors.toList());

        complexDiscountedProducts.addAll(complexDiscounted);

        for (PdfProduct toRemove : complexDiscountedProducts) {
            simpleProducts.remove(toRemove);
        }

        for (Map.Entry<String, List<PdfProduct>> entry: groupedProducts.entrySet()) {
            List<PdfProduct> pairs = entry.getValue();
            if (pairs.size() == 1) {
                combinedProducts.add(ProductPair.builder().leftProduct(pairs.get(0)).rightProduct(pairs.get(0)).build());
            } else if (pairs.size() == 2) {
                combinedProducts.add(ProductPair.builder().leftProduct(pairs.get(0)).rightProduct(pairs.get(1)).build());
            } else {
                System.out.println("Forma incorecta de pereche de produse: " + pairs.size());
            }
        }

        for (PdfProduct simpleProduct : simpleProducts) {
            if (simpleProduct.getCharacteristics() != null && simpleProduct.getCharacteristics().size() > 0) {
                characteristicsProducts.addLast(simpleProduct);
            }
        }

        for (PdfProduct toRemove : characteristicsProducts) {
            simpleProducts.remove(toRemove);
        }

        // This is the product which will be written on a box which is outside from the content of the PDF page
        // The first box is usually drawn with a bigger border and that is not ok.
        dummyProductList.add(
                PdfProduct.builder()
                        .productLink("www.sodent.ro")
                        .productNameLine1("Denumire linia numarul 112345 Denumir Denumire linia numarul 2")
                        .productNameLine2("")
                        .productDescLine1("Denumire linia numarul 112345 Denumir Denumire linia numarul 2")
                        .productDescLine2("")
                        .strikeThroughPrice("30")
                        .fullPrice("12344")
                        .brandImagePath("/base_images/brandImage.png")
                        .characteristics(Arrays.asList("Caracteristici 1", "Caracteristici 2 "))
                        .discountPercentage("-17%")
                        .imagePath("/base_images/12_pe_pagina.jpg")
                        .build()
        );


        System.out.println(" ");
        System.out.println("Numar total produse simple: " + simpleProducts.size());
        System.out.println("Numar total produse cu discount complex: " + complexDiscountedProducts.size());
        System.out.println("Numar total produse 1 + 1: " + combinedProducts.size());
        System.out.println("Numar total produse cu caracteristici: " + characteristicsProducts.size());
        System.out.println(" ");

    }

    private static void removeInvalidProducts() {
        List<PdfProduct> temp = new ArrayList<>();
        for (PdfProduct product : simpleProducts) {
            if (product.getBrandImagePath().endsWith("/")) {
                temp.add(product);
            }
        }

        for (PdfProduct invalidProducts : temp) {
            System.out.println("PRODUS INVALID: " + invalidProducts.getProductLink());
            simpleProducts.remove(invalidProducts);
        }
    }

    public Optional<PdfProduct> retrieveProduct() {
        return simpleProducts.size() > 0 ? Optional.of(simpleProducts.pop()) : Optional.empty();
    }

    public Optional<PdfProduct> retrieveComplexProduct() {
        return complexDiscountedProducts.size() > 0 ? Optional.of(complexDiscountedProducts.pop()) : Optional.empty();
    }

    public Optional<ProductPair> retrievePair() {
        return combinedProducts.size() > 0 ? Optional.of(combinedProducts.pop()) : Optional.empty();
    }

    public Optional<PdfProduct> retrieveCharacteristicsProduct() {
        return characteristicsProducts.size() > 0 ? Optional.of(characteristicsProducts.pop()) : Optional.empty();
    }

    public int simpleProductSize() {
        return simpleProducts.size();
    }

    public int complexProductSize() { return complexDiscountedProducts.size(); }

    public int pairProductSize() {
        return combinedProducts.size();
    }

    public int characteristicsProductSize() {
        return characteristicsProducts.size();
    }

    public PdfProduct retrieveDummyProduct() {
        return dummyProductList.get(0);
    }
}