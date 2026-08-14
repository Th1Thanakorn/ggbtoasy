package com.thana.ggb.utils;

public class ParsingUtil {

    public static boolean isDouble(String s) {
        if (s == null || s.isBlank()) {
            return false;
        }

        try {
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
