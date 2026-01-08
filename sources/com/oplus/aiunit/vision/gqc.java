package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamExportVideoEngine.kt */
/* loaded from: classes6.dex */
public final class gqc extends Lambda implements Function0<String> {
    final /* synthetic */ ok7 $options;
    final /* synthetic */ ColorSpace $videoColorSpace;
    final /* synthetic */ aqc this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gqc(ok7 ok7, aqc aqc, ColorSpace colorSpace) {
        super(0);
        this.$options = ok7;
        this.this$0 = aqc;
        this.$videoColorSpace = colorSpace;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getVideoEncoderColorPrimaries] shouldPreserveColorSpace=" + this.$options.j + ", isWideColorGamut=" + this.this$0.b + ", videoColorSpace=" + this.$videoColorSpace;
    }
}
