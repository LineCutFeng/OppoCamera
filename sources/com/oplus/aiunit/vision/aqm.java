package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformEffectComponent.kt */
/* loaded from: classes10.dex */
public final class aqm extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $finalImgRectF;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aqm(RectF rectF) {
        super(0);
        this.$finalImgRectF = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateEffectArea] finalImgRectF.isEmpty=" + this.$finalImgRectF + ", skip show effect.";
    }
}
