package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import com.oplus.tbl.exoplayer2.Effect;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public interface GlEffect extends Effect {
    default boolean isNoOp(int i, int i2) {
        return false;
    }

    GlShaderProgram toGlShaderProgram(Context context, boolean z);
}
