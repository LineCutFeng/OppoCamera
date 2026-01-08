package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class iv6 extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $clipRect;
    final /* synthetic */ boolean $withAnimation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iv6(RectF rectF, boolean z) {
        super(0);
        this.$clipRect = rectF;
        this.$withAnimation = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyClipFrameUpdated] rect=" + this.$clipRect + " withAnimation=" + this.$withAnimation;
    }
}
