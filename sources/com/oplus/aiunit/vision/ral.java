package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickerVM.kt */
/* loaded from: classes10.dex */
public final class ral extends zyl {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ral(int i) {
        super(AvEffect.f0.b, i, false, null, 12);
        AvEffect.f0.f14103a.getClass();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        d().clear();
        d().putAll((Map<? extends String, ? extends Object>) yde.d());
    }
}
