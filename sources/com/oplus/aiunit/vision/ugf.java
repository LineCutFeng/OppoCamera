package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class ugf extends Lambda implements Function0<Boolean> {
    public static final ugf INSTANCE = new ugf();

    public ugf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_camera_proxdr", false, 6));
    }
}
