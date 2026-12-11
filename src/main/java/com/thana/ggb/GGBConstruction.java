package com.thana.ggb;

import com.thana.ggb.asy.CircleAsy;
import com.thana.ggb.asy.IAsyBase;
import com.thana.ggb.asy.PointAsy;
import com.thana.ggb.asy.SegmentAsy;
import com.thana.ggb.objects.*;
import com.thana.ggb.utils.AsyPenHelper;

import java.util.ArrayList;
import java.util.Optional;

public class GGBConstruction {

    public final AsyPenHelper penHelper = new AsyPenHelper();

    private final ArrayList<GGBPoint> points = new ArrayList<>();
    private final ArrayList<GGBSegment> segments = new ArrayList<>();
    private final ArrayList<GGBConic> conics = new ArrayList<>();
    private final ArrayList<GGBPolygon> polygons = new ArrayList<>();

    // conics
    private final ArrayList<GGBCircle> circles = new ArrayList<>();

    private final ArrayList<IAsyBase> asyObjects = new ArrayList<>();

    private final ArrayList<String> defineTasks = new ArrayList<>();
    private final ArrayList<String> fillDrawTasks = new ArrayList<>();
    private final ArrayList<String> drawTasks = new ArrayList<>();
    private final ArrayList<String> dotTasks = new ArrayList<>();
    private final ArrayList<String> labelTasks = new ArrayList<>();

    // map
//    private final HashMap<String, GGBObject> objectMaps = new HashMap<>();

    public GGBConstruction() {

    }

    public void addPoints(GGBPoint pt) {
        points.add(pt);
//        objectMaps.put(pt.getLabel(), pt);
    }

    public void addSegments(GGBSegment segment) {
        segments.add(segment);
        penHelper.addColor(segment.getColor());
//        objectMaps.put(segment.getLabel(), segment);
    }

    public void addConics(GGBConic conic) {
        conics.add(conic);
        penHelper.addColor(conic.getColor());
//        objectMaps.put(conic.getLabel(), conic);
    }

    public void addCircles(GGBCircle circle) {
        circles.add(circle);
    }

    public void addPolygons(GGBPolygon polygon) {
        polygons.add(polygon);
    }

    public GGBPoint findPointWithLabel(String label) {
        Optional<GGBPoint> optional = points.stream().filter((obj) -> obj.getLabel().equals(label)).findFirst();
        return optional.orElse(null);
    }

    public GGBSegment findSegmentWithLabel(String label) {
        Optional<GGBSegment> optional = segments.stream().filter((obj) -> obj.getLabel().equals(label)).findFirst();
        return optional.orElse(null);
    }

    public GGBConic findConicWithLabel(String label) {
        Optional<GGBConic> optional = conics.stream().filter((obj) -> obj.getLabel().equals(label)).findFirst();
        return optional.orElse(null);
    }

    public void mapToAsy() {
        // reset
        asyObjects.clear();

        // add (point -> segment)
        points.forEach((obj) -> asyObjects.add(new PointAsy(obj)));
        segments.forEach((obj) -> asyObjects.add(new SegmentAsy(obj)));
        circles.forEach((obj) -> asyObjects.add(new CircleAsy(obj)));

        // add tasks
        for (IAsyBase base : asyObjects) {
            String defineString = base.defineTask(this);
            String fillDrawString = base.fillDrawTask(this);
            String drawString = base.drawTask(this);
            String dotString = base.dotTask(this);
            String labelString = base.labelTask(this);


            if (!defineString.isEmpty()) defineTasks.add(defineString);
            if (!fillDrawString.isEmpty()) fillDrawTasks.add(fillDrawString);
            if (!drawString.isEmpty()) drawTasks.add(drawString);
            if (!dotString.isEmpty()) dotTasks.add(dotString);
            if (!labelString.isEmpty()) labelTasks.add(labelString);
        }
    }

    public String compileToAsy() {
        StringBuilder builder = new StringBuilder();
        builder.append("size(9cm);\n");
        builder.append("import geometry;\n");
        builder.append("import graph;\n");

        // define pens
        builder.append("\n");
        builder.append(this.penHelper.defineAllPens());

        // definition begin
        builder.append("\n");
        defineTasks.forEach((str) -> builder.append(str).append("\n"));

        fillDrawTasks.forEach((str) -> builder.append(str).append("\n"));
        builder.append("\n");
        drawTasks.forEach((str) -> builder.append(str).append("\n"));
        builder.append("\n");
        dotTasks.forEach((str) -> builder.append(str).append("\n"));
        builder.append("\n");
        labelTasks.forEach((str) -> builder.append(str).append("\n"));

        return builder.toString();
    }
}
