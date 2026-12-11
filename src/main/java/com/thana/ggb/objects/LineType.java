package com.thana.ggb.objects;

import java.util.Arrays;

public enum LineType {
    NORMAL(0),
    LONG_DASHED(15),
    SMALL_DASHED(10),
    DOTTED(20);

    private final int type;

    LineType(int type) {
        this.type = type;
    }

    public static LineType fromType(int type) {
        return Arrays.stream(values()).toList().stream().filter((obj) -> obj.type == type).toList().get(0);
    }
}
