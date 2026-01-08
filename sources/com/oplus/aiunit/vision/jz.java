package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionSection.kt */
/* loaded from: classes10.dex */
public final class jz extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $cropRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jz(RectF rectF) {
        super(0);
        this.$cropRect = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "algoDoneObserver. cropRect" + this.$cropRect + " is empty. skip.";
    }
}
