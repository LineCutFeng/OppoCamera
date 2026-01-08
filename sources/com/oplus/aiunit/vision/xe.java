package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AILogoVM.kt */
/* loaded from: classes10.dex */
public final class xe extends zyl {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xe(int i, Float f) {
        super(AvEffect.a.b, i, false, f, 4);
        AvEffect.a.f14092a.getClass();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        this.g.addAll(0, yde.m());
    }
}
