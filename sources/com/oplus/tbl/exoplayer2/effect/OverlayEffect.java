package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public final class OverlayEffect implements GlEffect {
    private final ImmutableList<TextureOverlay> overlays;

    public OverlayEffect(ImmutableList<TextureOverlay> immutableList) {
        this.overlays = immutableList;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public BaseGlShaderProgram toGlShaderProgram(Context context, boolean z) {
        return new OverlayShaderProgram(z, this.overlays);
    }
}
