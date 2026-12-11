package com.thana.ggb.objects;

import java.util.Arrays;

public enum LineDecorations {
    NORMAL(0),
    ONE_TICK(1),
    TWO_TICKS(2),
    THREE_TICKS(3),
    ONE_ARROW(4),
    TWO_ARROWS(5),
    THREE_ARROWS(6);

    private int type;

    LineDecorations(int type) {
        this.type = type;
    }

    public static LineDecorations fromType(int type) {
        return Arrays.stream(values()).toList().stream().filter((obj) -> obj.type == type).toList().get(0);
    }
}
