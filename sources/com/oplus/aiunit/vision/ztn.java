package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterStyleAdapter.kt */
/* loaded from: classes10.dex */
public final class ztn extends Lambda implements Function0<Boolean> {
    public static final ztn INSTANCE = new ztn();

    public ztn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.d("feature_is_support_hassel_watermark", false, false));
    }
}
