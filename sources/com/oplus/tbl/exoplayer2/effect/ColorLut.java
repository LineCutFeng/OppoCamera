package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public interface ColorLut extends GlEffect {
    int getLength(long j);

    int getLutTextureId(long j);

    void release();

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    default GlShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new ColorLutShaderProgram(context, this, z);
    }
}
