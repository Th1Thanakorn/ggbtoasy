package com.thana.ggb.asy;

import com.thana.ggb.GGBConstruction;
import com.thana.ggb.objects.GGBCircle;

public class CircleAsy implements IAsyBase {

    private final GGBCircle circle;

    public CircleAsy(GGBCircle circle) {
        this.circle = circle;
    }

    @Override
    public String defineTask(GGBConstruction construction) {
        // define by circumcircle
        if (circle.getPoints() != null) {
            String[] allPoints = circle.getPoints();
            return String.format("path circ_%s = circumcircle(point_%s, point_%s, point_%s);", circle.getBaseConic().getLabel(), allPoints[0], allPoints[1], allPoints[2]);
        }

        // define by center and another point
        else if (circle.getAnotherPoint() != null) {
            return String.format("path circ_%s = circle(point_%s, abs(point_%s - point_%s));", circle.getBaseConic().getLabel(), circle.getCenter(), circle.getCenter(), circle.getAnotherPoint());
        }

        // define by center and radius
        else if (circle.getRadius() > -1d && circle.getCenter() != null) {
            return String.format("path circ_%s = circle(point_%s, %.15f);", circle.getBaseConic().getLabel(), circle.getCenter(), circle.getRadius());
        }
        return "";
    }

    @Override
    public String drawTask(GGBConstruction construction) {
        if (!circle.getBaseConic().isObjectVisible()) return "";

        String penName = construction.penHelper.getPenName(circle.getBaseConic().getColor());

        AsyPen pen = new AsyPen();
        pen.insert(penName);
        pen.addLineStyle(circle.getBaseConic().getLineType());

        if (circle.getBaseConic().getThickness() != 5) {
            pen.setLineWidth(circle.getBaseConic().getThickness());
        }

        return String.format("draw(circ_%s, " + pen + ");", circle.getBaseConic().getLabel());
    }

    @Override
    public String fillDrawTask(GGBConstruction construction) {
        return "";
    }

    @Override
    public String dotTask(GGBConstruction construction) {
        return "";
    }

    @Override
    public String labelTask(GGBConstruction construction) {
        return "";
    }
}
