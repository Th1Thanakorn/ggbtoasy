package com.thana.ggb.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LabelHelper {

    private static final Pattern SUBSTACK_MATCHER = Pattern.compile("(?<normal>\\w+)_(?<sub>\\w+)");
    private static final Pattern PRIME_MATCHER = Pattern.compile("prime");

    public static String cleanLabel(String in) {
        in = in.replaceAll("\\{", "").replaceAll("\\}", "");
        in = in.replaceAll("\\'", "prime");
        return in;
    }

    public static String toTexLabel(String in) {
        Matcher primeMatcher = PRIME_MATCHER.matcher(in);
        in = primeMatcher.replaceAll("'");

        Matcher substackMatcher = SUBSTACK_MATCHER.matcher(in);
        if (substackMatcher.matches()) {
            String normal = substackMatcher.group("normal");
            String sub = substackMatcher.group("sub");
            return normal + "_" + "{" + sub + "}";
        }
        return in;
    }

    // uses (negative) offset Y
    public static double getLabelDir(double offsetX, double offsetY) {
        double R = 20.0d; // might adjust later
        double dirRad = Math.atan2(Math.sqrt(3)/2 * R - offsetY, 0.5d * R +offsetX);
        return Math.toDegrees(dirRad);
    }
}
