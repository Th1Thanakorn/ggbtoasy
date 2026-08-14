package com.thana.ggb.objects;

import com.thana.ggb.utils.LabelHelper;
import com.thana.ggb.utils.RGBHelper;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class GGBPoint extends GGBObject {

    private final String label;
    private final boolean objectVisibility;
    private final boolean labelVisibility;
    private final double pointX;
    private final double pointY;
    private final double labelOffsetX;
    private final double labelOffsetY;
    private final int objColor;

    public GGBPoint(String label, double x, double y) {
        this.label = label;
        this.objectVisibility = true;
        this.labelVisibility = true;
        this.pointX = x;
        this.pointY = y;
        this.objColor = 0;
        this.labelOffsetX = 0;
        this.labelOffsetY = 0;
    }

    public GGBPoint(String label, boolean objVisibility, boolean labelVisibility, double x, double y, int color, double labelOffsetX, double labelOffsetY) {
        this.label = label;
        this.objectVisibility = objVisibility;
        this.labelVisibility = labelVisibility;
        this.pointX = x;
        this.pointY = y;
        this.objColor = color;
        this.labelOffsetX = labelOffsetX;
        this.labelOffsetY = labelOffsetY;
    }

    @Override
    public ObjectType getType() {
        return ObjectType.POINT;
    }

    public String getLabel() {
        return label;
    }

    public boolean isObjectVisible() {
        return objectVisibility;
    }

    public boolean isLabelVisible() {
        return labelVisibility;
    }

    public double getPointX() {
        return pointX;
    }

    public double getPointY() {
        return pointY;
    }

    public double getLabelOffsetX() {
        return labelOffsetX;
    }

    public double getLabelOffsetY() {
        return labelOffsetY;
    }

    public static GGBPoint parsePoint(Element element) {
        Element visibility = (Element) element.getElementsByTagName("show").item(0);
        Element color = (Element) element.getElementsByTagName("objColor").item(0);
        Element coords = (Element) element.getElementsByTagName("coords").item(0);
        NodeList nl1 = element.getElementsByTagName("labelOffset");

        String label = element.getAttribute("label");
        label = LabelHelper.cleanLabel(label);

        boolean objVisibility = Boolean.parseBoolean(visibility.getAttribute("object"));
        boolean labelVisibility = Boolean.parseBoolean(visibility.getAttribute("label"));

        int r = Integer.parseInt(color.getAttribute("r"));
        int g = Integer.parseInt(color.getAttribute("g"));
        int b = Integer.parseInt(color.getAttribute("b"));

        int decimalColor = RGBHelper.rgbToDecimal(r, g, b);

        // GeoGebra default blue -> black
        if (decimalColor == 1402304 || decimalColor == 7236979) {
            decimalColor = 0;
        }

        double x = Double.parseDouble(coords.getAttribute("x"));
        double y = Double.parseDouble(coords.getAttribute("y"));
        double z = Double.parseDouble(coords.getAttribute("z"));

        // Get label offset
        double labelOffsetX = 0;
        double labelOffsetY = 0;

        if (nl1.getLength() > 0) {
            Element labelOffset = (Element) nl1.item(0);
            labelOffsetX = Double.parseDouble(labelOffset.getAttribute("x"));
            labelOffsetY = Double.parseDouble(labelOffset.getAttribute("y")); // (but) ggb saves as negative
        }

        return new GGBPoint(label, objVisibility, labelVisibility, x/z, y/z, decimalColor, labelOffsetX, labelOffsetY);
    }

    @Override
    public String toString() {
        return "Point: " + label + ", color: " + objColor + ", vis(obj/label): " + objectVisibility + "/" + labelVisibility + ", (x/y): " + pointX + "/" + pointY;
    }
}
