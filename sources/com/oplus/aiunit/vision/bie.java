package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusUhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class bie extends Lambda implements Function0<String> {
    final /* synthetic */ long $decodeStart;
    final /* synthetic */ Bitmap $gainContents;
    final /* synthetic */ Rect $gainDecodeRegion;
    final /* synthetic */ Rect $imageDecodeRegion;
    final /* synthetic */ Bitmap $newGainContents;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bie(Rect rect, Rect rect2, Bitmap bitmap, Bitmap bitmap2, long j) {
        super(0);
        this.$imageDecodeRegion = rect;
        this.$gainDecodeRegion = rect2;
        this.$gainContents = bitmap;
        this.$newGainContents = bitmap2;
        this.$decodeStart = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("decodeGainRegion. success. imageDecodeRegion=");
        sb.append(this.$imageDecodeRegion);
        sb.append(",decodeRegion=");
        sb.append(this.$gainDecodeRegion);
        sb.append(", gain#");
        sb.append(a42.v(this.$gainContents));
        sb.append(", gainContent#");
        sb.append(a42.v(this.$newGainContents));
        sb.append(",decodeTime=");
        return gg8.a(System.currentTimeMillis(), this.$decodeStart, sb);
    }
}
