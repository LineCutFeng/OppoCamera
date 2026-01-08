package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import androidx.annotation.RequiresApi;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@RequiresApi(26)
@UnstableApi
/* loaded from: classes11.dex */
public abstract class SeparableConvolution implements GlEffect {
    private final float scaleHeight;
    private final float scaleWidth;

    public SeparableConvolution() {
        this(1.0f, 1.0f);
    }

    public abstract ConvolutionFunction1D getConvolution(long j);

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new SeparableConvolutionShaderProgram(context, z, this, this.scaleWidth, this.scaleHeight);
    }

    public SeparableConvolution(float f, float f2) {
        this.scaleWidth = f;
        this.scaleHeight = f2;
    }
}
