package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransition.kt */
/* loaded from: classes8.dex */
public final class dvh extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $rect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dvh(Rect rect) {
        super(0);
        this.$rect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculationBySizeAndLimit] rect: " + this.$rect;
    }
}
