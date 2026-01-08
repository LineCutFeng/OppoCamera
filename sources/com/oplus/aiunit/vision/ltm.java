package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class ltm extends Lambda implements Function1<yde, Boolean> {
    public static final ltm INSTANCE = new ltm();

    public ltm() {
        super(1);
    }

    public final Boolean invoke(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "it");
        String e = yde.e();
        AvEffect.u.f14122a.getClass();
        return Boolean.valueOf(Intrinsics.areEqual(e, AvEffect.u.b));
    }
}
