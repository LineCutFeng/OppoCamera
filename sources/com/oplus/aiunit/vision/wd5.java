package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewConfiguration;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailGestureDetector.kt */
/* loaded from: classes9.dex */
public final class wd5 extends Lambda implements Function0<Float> {
    public static final wd5 INSTANCE = new wd5();

    public wd5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return Float.valueOf((float) ViewConfiguration.get(context).getScaledMinimumFlingVelocity());
    }
}
