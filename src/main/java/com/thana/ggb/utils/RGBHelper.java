package com.thana.ggb.utils;

public class RGBHelper {

    public static int rgbToDecimal(int r, int g, int b) {
        return (r << 16) | (g << 8) | b;
    }

    public static String decimalToHexString(int decimal) {
        int[] color = decimalToRGB(decimal);
        return rgbToHexString(color[0], color[1], color[2]);
    }

    public static String rgbToHexString(int r, int g, int b) {
        return String.format("%02x%02x%02x", r, g, b);
    }

    public static int[] decimalToRGB(int decimal) {
        return new int[] { (decimal >> 16) & 0xff, (decimal >> 8) & 0xff, decimal & 0xff };
    }
}
