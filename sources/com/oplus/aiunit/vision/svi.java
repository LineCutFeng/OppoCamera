package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ju4;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.processor.ResampleEffect;

/* compiled from: EffectFactory.kt */
@UnstableApi
/* loaded from: classes8.dex */
public final class svi implements ju4.a {

    /* renamed from: a  reason: collision with root package name */
    public final Float f10102a;

    public svi(Float f) {
        this.f10102a = f;
    }

    @Override // com.oplus.aiunit.vision.ju4.a
    public final Object a() {
        Float f = this.f10102a;
        if (f != null) {
            float floatValue = f.floatValue();
            if (!tgc.p(floatValue)) {
                kg8.s("ResampleEffectFactory", 3, null, pvi.INSTANCE, 4);
                return null;
            }
            ResampleEffect forcedScaleToFit = ResampleEffect.forcedScaleToFit(floatValue);
            kg8.c("ResampleEffectFactory", 3, new qvi(forcedScaleToFit, floatValue));
            return forcedScaleToFit;
        }
        kg8.s("ResampleEffectFactory", 3, null, rvi.INSTANCE, 4);
        return null;
    }
}
