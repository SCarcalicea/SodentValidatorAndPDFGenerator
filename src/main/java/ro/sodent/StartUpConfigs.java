package ro.sodent;

import ro.sodent.constants.PageType;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StartUpConfigs {

    public static Map<PageType, Integer> configureAndConfirm() {

        Scanner scanner = new Scanner(System.in);
        System.out.println(System.lineSeparator());
        System.out.println(System.lineSeparator());
        System.out.println("Selecteaza numarul de pagini pentru fiecare configuratie.");
        System.out.println("!!! Daca doresti ca una din configuratii sa nu apara, atunci trebuie sa introduci 0 ca si numar de pagini. !!!");
        System.out.println("Introduceti numarul de pagini pentru configuratia 1 (Pagina A -> 2 casute ):");
        int pagesForConfig1 = scanner.nextInt();
        Map<PageType, Integer> configurations = new HashMap<>();
        configurations.put(PageType.PAGINA_A, pagesForConfig1);

        System.out.println("Introduceti numarul de pagini pentru configuratia 2 (Pagina B -> 3 casute ):");
        int pagesForConfig2 = scanner.nextInt();
        configurations.put(PageType.PAGINA_B, pagesForConfig2);

        System.out.println("Introduceti numarul de pagini pentru configuratia 3 (Pagina C -> tabel jos ):");
        int pagesForConfig3 = scanner.nextInt();
        configurations.put(PageType.PAGINA_C, pagesForConfig3);

        System.out.println("Introduceti numarul de pagini pentru configuratia 4 (Pagina D -> 1 + 1 ):");
        int pagesForConfig4 = scanner.nextInt();
        configurations.put(PageType.PAGINA_D, pagesForConfig4);

        System.out.println("Introduceti numarul de pagini pentru configuratia 5 (Pagina E -> 12 casute egale ):");
        int pagesForConfig5 = scanner.nextInt();
        configurations.put(PageType.PAGINA_E, pagesForConfig5);

        System.out.println("Introduceti numarul de pagini pentru configuratia 6 (Pagina F -> 10 casute sus mici, mijloc mari ):");
        int pagesForConfig6 = scanner.nextInt();
        configurations.put(PageType.PAGINA_F, pagesForConfig6);

        System.out.println("Doresti sa apara pagina/paginile pentru brand-uri? (Y) / (N)");
        String brands = scanner.nextLine();
        brands = scanner.nextLine();
        configurations.put(PageType.BRANDS, brands.equalsIgnoreCase("Y") ? 5 : 0);

        configurations.put(PageType.COVERS, 2); // Covers are always generated

        // Summary and confirmation
        System.out.print("Confirmati setarile pentru generarea catalogului" + System.lineSeparator());
        System.out.print("Configuratia 1  (Pagina A -> 2 casute )  -> " + pagesForConfig1 + System.lineSeparator());
        System.out.print("Configuratia 2  (Pagina B -> 3 casute )  -> " + pagesForConfig2 + System.lineSeparator());
        System.out.print("Configuratia 3  (Pagina C -> tabel jos )  -> " + pagesForConfig3 + System.lineSeparator());
        System.out.print("Configuratia 4  (Pagina D -> 1 + 1 )  -> " + pagesForConfig4 + System.lineSeparator());
        System.out.print("Configuratia 5  (Pagina E -> 12 casute egale )  -> " + pagesForConfig5 + System.lineSeparator());
        System.out.print("Configuratia 6  (Pagina F -> 10 casute sus mici, mijloc mari ) -> " + pagesForConfig6 + System.lineSeparator());
        System.out.print("PRODUCATORI     (Pagina X)  -> " + brands + System.lineSeparator());
        System.out.println("!!! Configuratia ce are ca numar de pagini 0 nu va aparea in PDF-ul rezultat. !!!");
        System.out.println(System.lineSeparator());
        System.out.println("Pentru confirmare apasati (C), pentru anulare apasati orice tasta urmata de Enter.");
        String confirmation = scanner.nextLine();
        if (!confirmation.equalsIgnoreCase("c")) {
            System.exit(0);
        }

        return configurations;
    }
}