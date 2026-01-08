package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DoodleVM.kt */
/* loaded from: classes10.dex */
public final class wq5 extends zyl {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wq5(int i) {
        super(AvEffect.s.b, i, true, null, 8);
        AvEffect.s.f14120a.getClass();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        d().clear();
        d().putAll((Map<? extends String, ? extends Object>) yde.d());
    }
}
