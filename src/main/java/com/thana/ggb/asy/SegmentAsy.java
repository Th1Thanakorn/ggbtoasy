package com.thana.ggb.asy;

import com.thana.ggb.GGBConstruction;
import com.thana.ggb.objects.GGBSegment;

public class SegmentAsy implements IAsyBase {

    private final GGBSegment segment;

    public SegmentAsy(GGBSegment segment) {
        this.segment = segment;
    }

    @Override
    public String defineTask(GGBConstruction construction) {
        if (!segment.isObjectVisible()) return "";
        return String.format("path seg_%s = point_%s--point_%s;", segment.getLabel(), segment.getFirstEndpoint(), segment.getSecondEndPoint());
    }

    @Override
    public String drawTask(GGBConstruction construction) {
        if (!segment.isObjectVisible()) return "";

        int color = segment.getColor();
        String penName = construction.penHelper.getPenName(color);

        // pen
        AsyPen coloredPen = new AsyPen();
        coloredPen.insert(penName);

        AsyPen pen = new AsyPen();
        pen.insert(penName);
        pen.addLineStyle(segment.getLineType());
        if (this.segment.getThickness() != 5) {
            pen.setLineWidth(this.segment.getThickness());
        }

        StringBuilder builder = new  StringBuilder(String.format("draw(seg_%s, %s", this.segment.getLabel(), pen));

        // decorations
        int ticks = 0;
        int arrows = 0;
        switch(segment.getDecoration()) {
            case NORMAL -> {}
            case ONE_TICK -> ticks = 1;
            case TWO_TICKS -> ticks = 2;
            case THREE_TICKS -> ticks = 3;
            case ONE_ARROW -> arrows = 1;
            case TWO_ARROWS -> arrows = 2;
            case THREE_ARROWS -> arrows = 3;
        }
        if (ticks > 0) {
            String stick = ", StickIntervalMarker(1, " + ticks + ", p=" + coloredPen + ", size=0.3cm)";
            builder.append(stick);
        }

        builder.append(");");
        if (arrows > 0) {
            float step = 0.065f;
            float start = 0.5f - step*(arrows-1);

            for (int i = 0; i < arrows; i++) {
                builder.append("\n");
                builder.append(String.format("add(arrow(TeXHead, seg_%s, invisible, FillDraw(%s), Relative(%.3f), size=0.6mm));", segment.getLabel(), coloredPen, start + i*step*2));
            }
        }

        return builder.toString();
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
