package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalHdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class jvb extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $gainContents;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jvb(Bitmap bitmap) {
        super(0);
        this.$gainContents = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeGainRegion. copyRChannelToAlpha8 failed. " + a42.v(this.$gainContents);
    }
}
