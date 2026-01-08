package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public interface ConvolutionFunction1D {

    /* loaded from: classes11.dex */
    public interface Provider {
        Size configure(Size size);

        ConvolutionFunction1D getConvolution(long j);
    }

    float domainEnd();

    float domainStart();

    float value(float f);

    default float width() {
        return domainEnd() - domainStart();
    }
}
