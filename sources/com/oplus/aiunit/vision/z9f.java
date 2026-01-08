package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class z9f extends Lambda implements Function0<Boolean> {
    public static final z9f INSTANCE = new z9f();

    public z9f() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_uhdr_edit", false, 6));
    }
}
