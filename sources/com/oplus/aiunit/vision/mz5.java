package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.LocationManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicMapCover.kt */
/* loaded from: classes8.dex */
public final class mz5 extends Lambda implements Function0<LocationManager> {
    public static final mz5 INSTANCE = new mz5();

    public mz5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final LocationManager invoke() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Object systemService = context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return (LocationManager) systemService;
    }
}
