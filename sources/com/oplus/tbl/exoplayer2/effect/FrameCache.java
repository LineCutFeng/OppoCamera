package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import androidx.annotation.IntRange;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public final class FrameCache implements GlEffect {
    public final int capacity;

    public FrameCache(@IntRange(from = 1, to = 8) int i) {
        boolean z;
        if (i <= 0 || i >= 9) {
            z = false;
        } else {
            z = true;
        }
        Assertions.checkArgument(z);
        this.capacity = i;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new FrameCacheGlShaderProgram(context, this.capacity, z);
    }
}
