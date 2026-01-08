package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import androidx.annotation.IntRange;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public final class TimestampWrapper implements GlEffect {
    public final long endTimeUs;
    public final GlEffect glEffect;
    public final long startTimeUs;

    public TimestampWrapper(GlEffect glEffect, @IntRange(from = 0) long j, @IntRange(from = 0) long j2) {
        boolean z;
        boolean z2 = true;
        if (j < 0 || j2 < 0) {
            z = false;
        } else {
            z = true;
        }
        Assertions.checkArgument(z, "startTimeUs and endTimeUs must be non-negative.");
        Assertions.checkArgument(j2 <= j ? false : z2, "endTimeUs should be after startTimeUs.");
        this.glEffect = glEffect;
        this.startTimeUs = j;
        this.endTimeUs = j2;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public boolean isNoOp(int i, int i2) {
        return this.glEffect.isNoOp(i, i2);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new TimestampWrapperShaderProgram(context, z, this);
    }
}
