package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditVM.kt */
/* loaded from: classes10.dex */
public final class yxn extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
    public static final yxn INSTANCE = new yxn();

    public yxn() {
        super(1);
    }

    public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
        Intrinsics.checkNotNullParameter(entry, "it");
        return Boolean.valueOf(entry.getKey() instanceof syn);
    }
}
