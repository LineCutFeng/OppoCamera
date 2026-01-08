package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public interface GlMatrixTransformation extends GlEffect {
    default Size configure(int i, int i2) {
        return new Size(i, i2);
    }

    float[] getGlMatrixArray(long j);

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    default BaseGlShaderProgram toGlShaderProgram(Context context, boolean z) {
        return DefaultShaderProgram.create(context, ImmutableList.of(this), ImmutableList.of(), z);
    }
}
