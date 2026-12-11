package com.thana.ggb.asy;

import com.thana.ggb.GGBConstruction;

public interface IAsyBase {

    String defineTask(GGBConstruction construction);

    String drawTask(GGBConstruction construction);

    String fillDrawTask(GGBConstruction construction);

    String dotTask(GGBConstruction construction);

    String labelTask(GGBConstruction construction);
}
