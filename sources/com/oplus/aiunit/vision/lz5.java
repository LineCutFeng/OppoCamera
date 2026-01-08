package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicMapCover.kt */
/* loaded from: classes8.dex */
public final class lz5 extends Lambda implements Function0<Boolean> {
    public static final lz5 INSTANCE = new lz5();

    public lz5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
    }
}
