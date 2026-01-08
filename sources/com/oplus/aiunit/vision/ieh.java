package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PmStickerVM.kt */
/* loaded from: classes10.dex */
public final class ieh extends zyl {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ieh(int i) {
        super(AvEffect.b0.b, i, false, null, 12);
        AvEffect.b0.f14095a.getClass();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        d().clear();
        d().putAll((Map<? extends String, ? extends Object>) yde.d());
    }
}
