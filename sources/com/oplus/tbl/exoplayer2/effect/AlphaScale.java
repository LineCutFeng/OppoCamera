package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import androidx.annotation.FloatRange;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public final class AlphaScale implements GlEffect {
    private final float alphaScale;

    public AlphaScale(@FloatRange(from = 0.0d) float f) {
        boolean z;
        if (0.0f <= f) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        this.alphaScale = f;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public boolean isNoOp(int i, int i2) {
        if (this.alphaScale == 1.0f) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public AlphaScaleShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new AlphaScaleShaderProgram(context, z, this.alphaScale);
    }
}
