package com.oplus.tblplayer.processor;

import android.content.Context;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.oplus.tbl.exoplayer2.effect.BaseGlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.GlEffect;
import com.oplus.tbl.exoplayer2.util.Assertions;

/* loaded from: classes8.dex */
public class OverlayBlendTwoTextureEffect implements GlEffect {
    private final float alphaScale;

    public OverlayBlendTwoTextureEffect(@FloatRange(from = 0.0d) float f) {
        boolean z;
        if (0.0f <= f) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "Invalid input alpha-scale value: " + f);
        this.alphaScale = f;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    @NonNull
    public BaseGlShaderProgram toGlShaderProgram(@NonNull Context context, boolean z) {
        return new OverlayBlendTwoTextureShaderProgram(context, z, this.alphaScale, false);
    }
}
