package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class me1 extends Lambda implements Function0<String> {
    public static final me1 INSTANCE = new me1();

    public me1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[clearAdjustEffectCacheIfNeed], should not use cache";
    }
}
