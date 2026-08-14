package com.thana.ggb.objects;

import com.thana.ggb.utils.LabelHelper;
import com.thana.ggb.utils.RGBHelper;
import org.w3c.dom.Element;

// TODO: might be worked on later for another conic types
public class GGBConic extends GGBObject {

    private final String label;
    private final boolean objectVisibility;
    private final int objColor;
    private final boolean labelVisibility;
    private double thickness; // default = 5
    private int lineType;

    // eigenvalues
    private final double x0;
    private final double y0;
    private final double x1;
    private final double y1;

    // normal form
    private final double[] matrix;

    public GGBConic(String label, double x0, double y0, double x1, double y1, double[] matrix) {
        this.label = label;
        this.objectVisibility = true;
        this.labelVisibility = false;
        this.objColor = 0;
        this.thickness = 5;
        this.lineType = 0;

        this.x0 = x0;
        this.y0 = y0;
        this.x1 = x1;
        this.y1 = y1;
        this.matrix = matrix;
    }

    public GGBConic(String label, boolean objVisibility, boolean labelVisibility, int color, double x0, double y0, double x1, double y1, double[] matrix) {
        this.label = label;
        this.objectVisibility = objVisibility;
        this.labelVisibility = labelVisibility;
        this.objColor = color;
        this.thickness = 5;
        this.lineType = 0;

        this.x0 = x0;
        this.y0 = y0;
        this.x1 = x1;
        this.y1 = y1;
        this.matrix = matrix;
    }

    @Override
    public ObjectType getType() {
        return ObjectType.CONIC;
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

    public ConicType getConicType() {
        double A = matrix[0];
        double C = matrix[1];
        double B = matrix[3];

        double eps = 1e-9;
        if (Math.abs(B) < eps && Math.abs(A - C) < eps) {
            return ConicType.CIRCLE;
        }
        double discriminant = B * B - 4 * A * C;
        if (discriminant > eps) {
            return ConicType.HYPERBOLA;
        }
        return ConicType.ELLIPSE;
    }

    public void setLineType(int lineType) {
        this.lineType = lineType;
    }

    public void setThickness(double thickness) {
        this.thickness = thickness;
    }

    public static GGBConic parseConic(Element element) {
        Element visibility = (Element) element.getElementsByTagName("show").item(0);
        Element color = (Element) element.getElementsByTagName("objColor").item(0);
        Element eigenvectors = (Element) element.getElementsByTagName("eigenvectors").item(0);
        Element matrixElement = (Element) element.getElementsByTagName("matrix").item(0);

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

        // eigenvalues
        double x0 = Double.parseDouble(eigenvectors.getAttribute("x0"));
        double y0 = Double.parseDouble(eigenvectors.getAttribute("y0"));
        double x1 = Double.parseDouble(eigenvectors.getAttribute("x1"));
        double y1 = Double.parseDouble(eigenvectors.getAttribute("y1"));

        // matrix
        double[] matrix = new double[6];
        for (int i = 0; i < matrixElement.getAttributes().getLength(); ++i) {
            matrix[i] = Double.parseDouble(matrixElement.getAttributes().item(i).getNodeValue());
        }

        GGBConic conic = new GGBConic(label, objVisibility, labelVisibility, decimalColor, x0, y0, x1, y1, matrix);
        // line style
        Element lineStyle = (Element) element.getElementsByTagName("lineStyle").item(0);
        double thickness = Double.parseDouble(lineStyle.getAttribute("thickness"));
        int type = Integer.parseInt(lineStyle.getAttribute("type"));

        conic.setThickness(thickness);
        conic.setLineType(type);

        return conic;
    }

    @Override
    public String toString() {
        return "Conic: " + label + ", color: " + objColor + ", vis(obj/label): " + objectVisibility + "/" + labelVisibility + ", conic: " + getConicType().toString();
    }
}
