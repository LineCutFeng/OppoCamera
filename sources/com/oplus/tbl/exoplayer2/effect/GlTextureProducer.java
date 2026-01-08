package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.util.UnstableApi;

@UnstableApi
/* loaded from: classes11.dex */
public interface GlTextureProducer {

    /* loaded from: classes11.dex */
    public interface Listener {
        void onTextureRendered(GlTextureProducer glTextureProducer, GlTextureInfo glTextureInfo, long j, long j2);
    }

    void releaseOutputTexture(long j);
}
