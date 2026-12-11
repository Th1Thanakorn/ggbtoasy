package com.thana.ggb.objects;

import com.thana.ggb.utils.LabelHelper;
import com.thana.ggb.utils.RGBHelper;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class GGBSegment extends GGBObject {

    private final String label;
    private final boolean objectVisibility;
    private final int objColor;
    private final boolean labelVisibility;
    private double thickness; // default = 5
    private int lineType;
    private int decoration = 0;

    private String p1;
    private String p2;

    public GGBSegment(String label) {
        this.label = label;
        this.objectVisibility = true;
        this.labelVisibility = false;
        this.objColor = 0;
        this.thickness = 5;
        this.lineType = 0;
    }

    public GGBSegment(String label, boolean objVisibility, boolean labelVisibility, int color) {
        this.label = label;
        this.objectVisibility = objVisibility;
        this.labelVisibility = labelVisibility;
        this.objColor = color;
        this.thickness = 5;
        this.lineType = 0;
    }

    @Override
    public ObjectType getType() {
        return ObjectType.SEGMENT;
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

    public LineDecorations getDecoration() {
        return LineDecorations.fromType(decoration);
    }

    public String getFirstEndpoint() {
        return this.p1;
    }

    public String getSecondEndPoint() {
        return this.p2;
    }

    public int getColor() {
        return this.objColor;
    }

    public void setDecoration(int decoration) {
        this.decoration = decoration;
    }

    public void setEndpoints(String p1, String p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public void setLineType(int lineType) {
        this.lineType = lineType;
    }

    public void setThickness(double thickness) {
        this.thickness = thickness;
    }

    public static GGBSegment parseSegment(Element element) {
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
        if (decimalColor == 7236979 || decimalColor == 1402304) {
            decimalColor = 0;
        }

        GGBSegment segment = new GGBSegment(label, objVisibility, labelVisibility, decimalColor);
        // line style
        Element lineStyle = (Element) element.getElementsByTagName("lineStyle").item(0);
        double thickness = Double.parseDouble(lineStyle.getAttribute("thickness"));
        int type = Integer.parseInt(lineStyle.getAttribute("type"));

        segment.setThickness(thickness);
        segment.setLineType(type);

        // line decoration
        NodeList decorationList = element.getElementsByTagName("decoration");
        if (decorationList.getLength() > 0) {
            Element decor = (Element) decorationList.item(0);
            int decorType = Integer.parseInt(decor.getAttribute("type"));
            segment.setDecoration(decorType);
        }

        return segment;
    }

    @Override
    public String toString() {
        return "Segment: " + label + ", color: " + objColor + ", vis(obj/label): " + objectVisibility + "/" + labelVisibility + ", lineStyle(thickness,type) " + thickness + "/" + lineType;
    }
}
