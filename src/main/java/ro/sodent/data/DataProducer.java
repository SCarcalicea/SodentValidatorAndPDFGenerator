package ro.sodent.data;

import ro.sodent.datamodel.PdfProduct;
import ro.sodent.engine.PdfDataCollectorEngine;
import ro.sodent.utils.Utils;

import java.io.IOException;
import java.util.*;

public class DataProducer {

    private static final LinkedList<PdfProduct> simpleProducts = new LinkedList<>();
    private static final LinkedList<ProductPair> combinedProducts = new LinkedList<>();
    private static final LinkedList<PdfProduct> characteristicsProducts = new LinkedList<>();

    public DataProducer() throws IOException {
        init();
    }

    private void init() throws IOException {
        List<PdfProduct> products = PdfDataCollectorEngine.collectDiscountedProducts();
        Map<String, List<PdfProduct>> groupedProducts = Utils.moveProductsIntoGroups(products);
        simpleProducts.addAll(products);

        removeInvalidProducts();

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

    public Optional<ProductPair> retrievePair() {
        return combinedProducts.size() > 0 ? Optional.of(combinedProducts.pop()) : Optional.empty();
    }

    public Optional<PdfProduct> retrieveCharacteristicsProduct() {
        return characteristicsProducts.size() > 0 ? Optional.of(characteristicsProducts.pop()) : Optional.empty();
    }

    public int simpleProductSize() {
        return simpleProducts.size();
    }

    public int pairProductSize() {
        return combinedProducts.size();
    }

    public int characteristicsProductSize() {
        return characteristicsProducts.size();
    }
}