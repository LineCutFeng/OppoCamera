package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoeViewAnimationManager.kt */
/* loaded from: classes10.dex */
public final class f74 extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $cropRatio;
    final /* synthetic */ RectF $finalArea;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f74(RectF rectF, RectF rectF2) {
        super(0);
        this.$cropRatio = rectF;
        this.$finalArea = rectF2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startFinalAnimation. cropRatio=" + this.$cropRatio + ", finalArea=" + this.$finalArea;
    }
}
