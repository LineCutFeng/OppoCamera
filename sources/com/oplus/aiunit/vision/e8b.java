package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: InternalPageTransitionMaker.kt */
/* loaded from: classes8.dex */
public final class e8b extends Lambda implements Function0<Boolean> {
    public static final e8b INSTANCE = new e8b();

    public e8b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_product_light", false, 6));
    }
}
