package com.thana.ggb.objects;

import com.thana.ggb.utils.LabelHelper;
import com.thana.ggb.utils.RGBHelper;
import org.w3c.dom.Element;

import java.util.ArrayList;

public class GGBPolygon extends GGBObject {

    private final String label;
    private final boolean objectVisibility;
    private final int objColor;
    private final boolean labelVisibility;
    private double thickness; // default = 5
    private int lineType;

    private ArrayList<String> vertices = new ArrayList<>();

    public GGBPolygon(String label) {
        this.label = label;
        this.objectVisibility = true;
        this.labelVisibility = false;
        this.objColor = 0;
        this.thickness = 5;
        this.lineType = 0;
    }

    public GGBPolygon(String label, boolean objVisibility, boolean labelVisibility, int color) {
        this.label = label;
        this.objectVisibility = objVisibility;
        this.labelVisibility = labelVisibility;
        this.objColor = color;
        this.thickness = 5;
        this.lineType = 0;
    }

    @Override
    public ObjectType getType() {
        return ObjectType.POLYGON;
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

    public double getThickness() {
        return thickness;
    }

    public LineType getLineType() {
        return LineType.fromType(this.lineType);
    }

    public int getColor() {
        return this.objColor;
    }

    public void addVertex(String label) {
        this.vertices.add(label);
    }

    public void setLineType(int lineType) {
        this.lineType = lineType;
    }

    public void setThickness(double thickness) {
        this.thickness = thickness;
    }

    public static GGBPolygon parsePolygon(Element element) {
        Element visibility = (Element) element.getElementsByTagName("show").item(0);
        Element color = (Element) element.getElementsByTagName("objColor").item(0);

        String label = element.getAttribute("label");
        label = LabelHelper.cleanLabel(label);

        boolean objVisibility = Boolean.parseBoolean(visibility.getAttribute("object"));
        boolean labelVisibility = Boolean.parseBoolean(visibility.getAttribute("label"));

        int r = Integer.parseInt(color.getAttribute("r"));
        int g = Integer.parseInt(color.getAttribute("g"));
        int b = Integer.parseInt(color.getAttribute("b"));
        int decimalColor = RGBHelper.rgbToDecimal(r, g, b);

        // default -> black
        if (decimalColor == 7236979) {
            decimalColor = 0;
        }

        GGBPolygon polygon = new GGBPolygon(label, objVisibility, labelVisibility, decimalColor);
        // line style
        Element lineStyle = (Element) element.getElementsByTagName("lineStyle").item(0);
        double thickness = Double.parseDouble(lineStyle.getAttribute("thickness"));
        int type = Integer.parseInt(lineStyle.getAttribute("type"));

        polygon.setThickness(thickness);
        polygon.setLineType(type);

        return polygon;
    }

    @Override
    public String toString() {
        return "Conic: " + label + ", color: " + objColor + ", vis(obj/label): " + objectVisibility + "/" + labelVisibility;
    }
}
