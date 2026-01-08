package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SnapCalculator.kt */
/* loaded from: classes9.dex */
public final class mzk extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $maxRectF;
    final /* synthetic */ Ref.FloatRef $maxScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mzk(Ref.FloatRef floatRef, RectF rectF) {
        super(0);
        this.$maxScale = floatRef;
        this.$maxRectF = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateScale] result scale: " + this.$maxScale.element + ", " + this.$maxRectF;
    }
}
