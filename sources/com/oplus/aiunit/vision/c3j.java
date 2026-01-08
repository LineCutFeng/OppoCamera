package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkPopupHelper.kt */
/* loaded from: classes8.dex */
public final class c3j extends Lambda implements Function0<Boolean> {
    public static final c3j INSTANCE = new c3j();

    public c3j() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_photo_editor_watermark", false, 6));
    }
}
