package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformAnimator.kt */
/* loaded from: classes9.dex */
public final class gpm extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $fromRect;
    final /* synthetic */ RectF $toRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gpm(RectF rectF, RectF rectF2) {
        super(0);
        this.$fromRect = rectF;
        this.$toRect = rectF2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[evoluteContentSizeChange] unnecessary evolute, " + this.$fromRect + " -> " + this.$toRect;
    }
}
