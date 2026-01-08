package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class c7 extends Lambda implements Function1<yde, Boolean> {
    public static final c7 INSTANCE = new c7();

    public c7() {
        super(1);
    }

    public final Boolean invoke(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "record");
        String e = yde.e();
        AvEffect.d.f14098a.getClass();
        return Boolean.valueOf(Intrinsics.areEqual(e, AvEffect.d.b));
    }
}
