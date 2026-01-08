package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelliFuncSwitchHelper.kt */
/* loaded from: classes10.dex */
public final class n5b extends Lambda implements Function0<Boolean> {
    public static final n5b INSTANCE = new n5b();

    public n5b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_intelli_func_recommend", false, 4));
    }
}
