package ro.sodent.utils;

import java.util.Arrays;
import java.util.List;

public class TextUtils {

    public static List<String> splitString(String input, int numberOfCharactersPerRow) {
        if (input.length() <= numberOfCharactersPerRow) {
            return Arrays.asList(input, " ");
        } else {
            int splitIndex = input.substring(0, numberOfCharactersPerRow).lastIndexOf(' ');
            if (splitIndex == -1) {
                splitIndex = numberOfCharactersPerRow - 1;
            }
            String firstLine = input.substring(0, splitIndex);
            String secondLine = input.substring(splitIndex).trim();
            if (secondLine.length() > numberOfCharactersPerRow) {
                secondLine = secondLine.substring(0, numberOfCharactersPerRow) + " ...";
            }

            if (secondLine.isEmpty() || secondLine.isBlank()) {
                secondLine = " ";
            }

            return Arrays.asList(firstLine, secondLine);
        }
    }

    public static String trimString (String input, int numberOfCharactersPerRow) {
        if (input.length() <= numberOfCharactersPerRow) {
            return input;
        } else {
            int splitIndex = input.substring(0, numberOfCharactersPerRow - 3).lastIndexOf(' ');
            if (splitIndex == -1) {
                splitIndex = numberOfCharactersPerRow - 1;
            }
            return input.substring(0, splitIndex) + "...";
        }
    }
}
