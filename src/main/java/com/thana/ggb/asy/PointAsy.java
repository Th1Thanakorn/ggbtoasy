package com.thana.ggb.asy;

import com.thana.ggb.GGBConstruction;
import com.thana.ggb.objects.GGBPoint;
import com.thana.ggb.utils.LabelHelper;

public class PointAsy implements IAsyBase {

    private final GGBPoint point;

    public PointAsy(GGBPoint point) {
        this.point = point;
    }

    @Override
    public String defineTask(GGBConstruction construction) {
        return String.format("pair point_%s = (%.16f, %.16f);", point.getLabel(), point.getPointX(), point.getPointY());
    }

    @Override
    public String drawTask(GGBConstruction construction) {
        return "";
    }

    @Override
    public String fillDrawTask(GGBConstruction construction) {
        return "";
    }

    @Override
    public String dotTask(GGBConstruction construction) {
        return point.isObjectVisible() ? String.format("dot(point_%s);", point.getLabel()) : "";
    }

    @Override
    public String labelTask(GGBConstruction construction) {
        String dir = String.format("dir(point_%s)", point.getLabel());

        double offsetX = point.getLabelOffsetX();
        double offsetY = point.getLabelOffsetY();
        if (offsetX != 0 && offsetY != 0) {
            dir = String.format("dir(%.4f)", LabelHelper.getLabelDir(offsetX, offsetY));
        }

        return (point.isObjectVisible() && point.isLabelVisible()) ? String.format("label(\"$%s$\", point_%s, %s);", LabelHelper.toTexLabel(point.getLabel()), point.getLabel(), dir) : "";
    }
}
