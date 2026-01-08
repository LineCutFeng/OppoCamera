package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileLayouter.kt */
/* loaded from: classes10.dex */
public final class s8m extends Lambda implements Function0<String> {
    final /* synthetic */ int $rotate;
    final /* synthetic */ RectF $visibleRate;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s8m(int i, RectF rectF) {
        super(0);
        this.$rotate = i;
        this.$visibleRate = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateVisibleRect, rotate = " + this.$rotate + ", visibleRate=" + this.$visibleRate;
    }
}
