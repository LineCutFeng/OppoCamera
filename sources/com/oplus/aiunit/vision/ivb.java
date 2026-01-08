package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalHdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class ivb extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $alpha8GainContents;
    final /* synthetic */ long $decodeEnd;
    final /* synthetic */ long $decodeStart;
    final /* synthetic */ Rect $gainDecodeRegion;
    final /* synthetic */ Bitmap $resizedGainContents;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ivb(Rect rect, Bitmap bitmap, Bitmap bitmap2, long j, long j2) {
        super(0);
        this.$gainDecodeRegion = rect;
        this.$alpha8GainContents = bitmap;
        this.$resizedGainContents = bitmap2;
        this.$decodeEnd = j;
        this.$decodeStart = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("decodeGainRegion. success. decodeRegion=");
        sb.append(this.$gainDecodeRegion);
        sb.append(", gain#");
        sb.append(a42.v(this.$alpha8GainContents));
        sb.append(", resizedGain#");
        sb.append(a42.v(this.$resizedGainContents));
        sb.append(",decodeTime=");
        sb.append(this.$decodeEnd - this.$decodeStart);
        sb.append(", convertTime=");
        return gg8.a(System.currentTimeMillis(), this.$decodeEnd, sb);
    }
}
