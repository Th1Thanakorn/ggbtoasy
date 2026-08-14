package com.thana.ggb.utils;

import java.util.ArrayList;

// cache all colored pens
public class AsyPenHelper {

    private final ArrayList<Integer> penColors = new ArrayList<>();

    public AsyPenHelper() {

    }

    public void addColor(int color) {
        if (!penColors.contains(color)) {
            penColors.add(color);
        }
    }

    public String defineAllPens() {
        StringBuilder builder = new StringBuilder();
        penColors.forEach((dec) -> {
            int[] rgb = RGBHelper.decimalToRGB(dec);
            String hex = RGBHelper.rgbToHexString(rgb[0], rgb[1], rgb[2]);
            builder.append(String.format("pen pen_%s = RGB(%d, %d, %d);\n", hex, rgb[0], rgb[1], rgb[2]));
        });
        return builder.toString();
    }

    public String getPenName(int color) {
        return "pen_" + RGBHelper.decimalToHexString(color);
    }
}
