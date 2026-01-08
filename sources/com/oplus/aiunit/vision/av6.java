package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class av6 extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $cropRectInTimeline;
    final /* synthetic */ float $scale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public av6(RectF rectF, float f) {
        super(0);
        this.$cropRectInTimeline = rectF;
        this.$scale = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[encodeTransformData] cropRectInTimeline=" + this.$cropRectInTimeline + ", scale=" + this.$scale;
    }
}
