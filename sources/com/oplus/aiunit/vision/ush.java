package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class ush extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $clipRect;
    final /* synthetic */ boolean $withAnimation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ush(RectF rectF, boolean z) {
        super(0);
        this.$clipRect = rectF;
        this.$withAnimation = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyClipFrameChanged] clipRect=" + this.$clipRect + " withAnimation=" + this.$withAnimation;
    }
}
