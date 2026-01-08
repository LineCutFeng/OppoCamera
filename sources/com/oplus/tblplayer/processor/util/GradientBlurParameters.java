package com.oplus.tblplayer.processor.util;

import com.oplus.tbl.exoplayer2.C;
import com.oplus.tbl.exoplayer2.util.Assertions;

/* loaded from: classes8.dex */
public final class GradientBlurParameters {
    public static final GradientBlurParameters DEFAULT = new GradientBlurParameters(-1.0f, -1.0f, -1, -1);
    public float endBlurriness;
    public long endTimeUs;
    public float startBlurriness;
    public long startTimeUs;

    public GradientBlurParameters(float f, float f2, long j, long j2) {
        boolean z;
        if (j2 >= j) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        this.startBlurriness = f;
        this.endBlurriness = f2;
        this.startTimeUs = C.msToUs(j);
        this.endTimeUs = C.msToUs(j2);
    }
}
