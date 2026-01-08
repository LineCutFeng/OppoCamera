package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.l62;
import com.oplus.aiunit.vision.yy4;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class y7o {
    public static final long a(qlc qlc) {
        String str;
        wy4 wy4 = (wy4) yy4.a.a(qlc.o()).get(CropRatio.RATIO_1_1);
        if (wy4 == null || (str = wy4.toString()) == null) {
            str = "";
        }
        return l62.c.a(qlc.p(), qlc.x(), qlc.z(), str);
    }
}
