package com.thana.ggb.objects;

public class GGBCircle {

    private final GGBConic baseConic;
    private String center = null;
    private String anotherPoint = null;
    private String[] points = null;
    private double radius = -1;

    public GGBCircle(GGBConic conic) {
        this.baseConic = conic;
    }

    public GGBConic getBaseConic() {
        return baseConic;
    }

    public void setCenter(String center) {
        this.center = center;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setPoints(String[] points) {
        this.points = points;
    }

    public void setAnotherPoint(String anotherPoint) {
        this.anotherPoint = anotherPoint;
    }

    public double getRadius() {
        return radius;
    }

    public String getCenter() {
        return center;
    }

    public String[] getPoints() {
        return points;
    }

    public String getAnotherPoint() {
        return anotherPoint;
    }
}
