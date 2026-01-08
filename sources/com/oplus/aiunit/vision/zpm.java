package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformEffectComponent.kt */
/* loaded from: classes10.dex */
public final class zpm extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $originalImgRectF;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zpm(RectF rectF) {
        super(0);
        this.$originalImgRectF = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateEffectArea] originalImgRectF.isEmpty=" + this.$originalImgRectF + ", skip show effect.";
    }
}
