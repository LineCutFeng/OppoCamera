package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class nah extends Lambda implements Function0<String> {
    public static final nah INSTANCE = new nah();

    public nah() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermarkMaster.isOnlyOverlay] decodeBitmapSafely result is null";
    }
}
