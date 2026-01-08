package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
final class SpeedChangeShaderProgram extends PassthroughShaderProgram {
    private final float speed;

    public SpeedChangeShaderProgram(float f) {
        this.speed = f;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.PassthroughShaderProgram, com.oplus.tbl.exoplayer2.effect.GlShaderProgram
    public void queueInputFrame(GlObjectsProvider glObjectsProvider, GlTextureInfo glTextureInfo, long j) {
        super.queueInputFrame(glObjectsProvider, glTextureInfo, (long) (((float) j) / this.speed));
    }
}
