package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class o9f extends Lambda implements Function0<Boolean> {
    public static final o9f INSTANCE = new o9f();

    public o9f() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_camera_proxdr", false, 6));
    }
}
