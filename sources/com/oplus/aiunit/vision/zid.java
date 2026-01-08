package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NetworkSpeedMeasurer.kt */
/* loaded from: classes9.dex */
public final class zid extends Lambda implements Function0<Integer> {
    public static final zid INSTANCE = new zid();

    public zid() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return Integer.valueOf(context.getApplicationInfo().uid);
    }
}
