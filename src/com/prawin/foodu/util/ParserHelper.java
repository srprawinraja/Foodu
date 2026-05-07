package com.prawin.foodu.util;

public class ParserHelper {
    public static boolean isYes(String input) {
        if (input == null) return false;
        String trimmed = input.trim();
        if (trimmed.isEmpty()) return false;
        char first = trimmed.charAt(0);
        return first == 'Y' || first == 'y';
    }
    public static boolean isCard(String input) {
        if (input == null) return false;
        String trimmed = input.trim();
        if (trimmed.isEmpty()) return false;

        char first = trimmed.charAt(0);
        return first == 'C' || first == 'c';
    }
    public static boolean isCash(String input) {
        if (input == null) return false;
        String trimmed = input.trim();
        if (trimmed.isEmpty()) return false;

        char first = trimmed.charAt(0);
        return first == 'C' || first == 'c';
    }
}
