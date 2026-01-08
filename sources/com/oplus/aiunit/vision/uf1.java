package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoCropImpl.kt */
/* loaded from: classes9.dex */
public final class uf1 extends Lambda implements Function0<String> {
    final /* synthetic */ int $bitmapHeight;
    final /* synthetic */ int $bitmapWidth;
    final /* synthetic */ Rect $subRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uf1(Rect rect, int i, int i2) {
        super(0);
        this.$subRect = rect;
        this.$bitmapWidth = i;
        this.$bitmapHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getCropRectFromSubRectInternal. SubRect is invalid. subRect=" + this.$subRect + ", bitmapWH=" + this.$bitmapWidth + 'x' + this.$bitmapHeight;
    }
}
