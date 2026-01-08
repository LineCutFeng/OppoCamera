package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkSheet.kt */
/* loaded from: classes10.dex */
public final class lzn extends Lambda implements Function0<String> {
    final /* synthetic */ isn $imagePack;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lzn(isn isn) {
        super(0);
        this.$imagePack = isn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[removeWatermark] hasWatermark=");
        isn isn = this.$imagePack;
        sb.append(isn != null ? Boolean.valueOf(isn.j()) : null);
        return sb.toString();
    }
}
