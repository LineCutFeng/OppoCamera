package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class bln extends Lambda implements Function0<String> {
    final /* synthetic */ double $tranX;
    final /* synthetic */ double $tranY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bln(double d, double d2) {
        super(0);
        this.$tranX = d;
        this.$tranY = d2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateVideoPosition tranX:" + this.$tranX + " tranY:" + this.$tranY;
    }
}
