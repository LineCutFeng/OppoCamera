package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalHdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class mvb extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $imageDecodeRegion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mvb(Rect rect) {
        super(0);
        this.$imageDecodeRegion = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeGainRegion. Failed. " + this.$imageDecodeRegion;
    }
}
