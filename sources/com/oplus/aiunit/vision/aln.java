package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class aln extends Lambda implements Function0<String> {
    final /* synthetic */ RectF $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aln(RectF rectF) {
        super(0);
        this.$it = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setWatermarkEffect, return " + this.$it;
    }
}
