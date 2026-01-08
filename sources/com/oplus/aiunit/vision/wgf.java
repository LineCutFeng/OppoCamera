package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class wgf extends Lambda implements Function0<Boolean> {
    public static final wgf INSTANCE = new wgf();

    public wgf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_low_performance_device", false, 6));
    }
}
