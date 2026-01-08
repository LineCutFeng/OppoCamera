package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SimpleSlidingSelectProcessor.kt */
/* loaded from: classes8.dex */
public final class uqk extends Lambda implements Function0<Boolean> {
    public static final uqk INSTANCE = new uqk();

    public uqk() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_product_light_low", false, 6));
    }
}
