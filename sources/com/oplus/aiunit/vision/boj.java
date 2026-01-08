package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SectionSelector.kt */
/* loaded from: classes9.dex */
public final class boj extends Lambda implements Function0<Boolean> {
    public static final boj INSTANCE = new boj();

    public boj() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_authorizing_on_secondary_display", false, 6));
    }
}
