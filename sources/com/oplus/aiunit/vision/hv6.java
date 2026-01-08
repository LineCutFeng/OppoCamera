package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class hv6 extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $clipRect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hv6(RectF rectF) {
        super(0);
        this.$clipRect = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyClipFrameUpdated] invalid clipRect=" + this.$clipRect;
    }
}
