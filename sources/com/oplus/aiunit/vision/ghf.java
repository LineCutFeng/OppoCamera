package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class ghf extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $outRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ghf(Rect rect) {
        super(0);
        this.$outRect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadCurrentSlotVisibleRect] currentSlotVisibleRect is empty,use container visible rect(" + this.$outRect + ')';
    }
}
