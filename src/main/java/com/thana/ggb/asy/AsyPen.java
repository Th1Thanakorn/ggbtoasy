package com.thana.ggb.asy;

import com.thana.ggb.objects.LineType;
import com.thana.ggb.utils.RGBHelper;

public class AsyPen {

    private int idx = 0;
    private StringBuilder pen = new StringBuilder();

    public void setColor(int color) {
        int[] array = RGBHelper.decimalToRGB(color);
        insert(String.format("RGB(%d,%d,%d)", array[0], array[1], array[2]));
    }

    public void addLineStyle(LineType type) {
        switch(type) {
            case NORMAL -> {}
            case DOTTED -> insert("dotted");
            case LONG_DASHED -> insert("dashed");
            case SMALL_DASHED -> insert("longdashdotted");
        }
    }

    public void setLineWidth(double lineWidth) {
        insert(String.format("linewidth(%.2f)", lineWidth / 5.0D));
    }

    public boolean isEmpty() {
        return idx == 0;
    }

    @Override
    public String toString() {
        return this.pen.toString();
    }

    public void insert(String s) {
        pen.append(idx == 0 ? s : "+"+ s);
        ++idx;
    }
}
