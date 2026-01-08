package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ju4;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.processor.FrameInterpolationEffect;

/* compiled from: EffectFactory.kt */
@UnstableApi
/* loaded from: classes8.dex */
public final class h68 implements ju4.a {
    @Override // com.oplus.aiunit.vision.ju4.a
    public final Object a() {
        FrameInterpolationEffect createBlendFrameInterpolationEffect = FrameInterpolationEffect.createBlendFrameInterpolationEffect(1);
        kg8.c("FrameFillEffectFactory", 3, new g68(createBlendFrameInterpolationEffect));
        return createBlendFrameInterpolationEffect;
    }
}
