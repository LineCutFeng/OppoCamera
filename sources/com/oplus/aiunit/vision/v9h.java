package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class v9h extends Lambda implements Function0<String> {
    public static final v9h INSTANCE = new v9h();

    public v9h() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermark.PATTERN_NORMAL] captureBitmap is null";
    }
}
