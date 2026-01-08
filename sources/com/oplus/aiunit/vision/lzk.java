package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SnapCalculator.kt */
/* loaded from: classes9.dex */
public final class lzk extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $rectF;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lzk(RectF rectF) {
        super(0);
        this.$rectF = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateScale]: not in polygon: " + this.$rectF;
    }
}
