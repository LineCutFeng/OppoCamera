package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkVM.kt */
/* loaded from: classes10.dex */
public final class h1o extends Lambda implements Function0<String> {
    final /* synthetic */ jsn $watermarkInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h1o(jsn jsn) {
        super(0);
        this.$watermarkInfo = jsn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[removeWatermark] hasWatermark=");
        jsn jsn = this.$watermarkInfo;
        sb.append(jsn != null ? Boolean.valueOf(jsn.i()) : null);
        return sb.toString();
    }
}
