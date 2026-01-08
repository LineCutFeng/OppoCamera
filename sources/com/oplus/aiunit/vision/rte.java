package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.tbl.exoplayer2.effect.GlEffect;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.PassthroughShaderProgram;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PassThroughEffect.kt */
@UnstableApi
/* loaded from: classes10.dex */
public final class rte implements GlEffect {
    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public final GlShaderProgram toGlShaderProgram(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PassthroughShaderProgram();
    }
}
