package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class w9h extends Lambda implements Function0<String> {
    public static final w9h INSTANCE = new w9h();

    public w9h() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermarkMaster.PATTERN_NORMAL] overlayDisplayRectF isEmpty = true";
    }
}
