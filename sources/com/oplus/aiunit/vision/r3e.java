package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveThumbnailParser.kt */
/* loaded from: classes10.dex */
public final class r3e extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ long $timeMs;
    final /* synthetic */ long $timeStart;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r3e(Bitmap bitmap, long j, long j2) {
        super(0);
        this.$bitmap = bitmap;
        this.$timeMs = j;
        this.$timeStart = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getThumbnailBitmap] from decode. size=[");
        mqa.a(this.$bitmap, sb, ", ");
        rpb.a(this.$bitmap, sb, "], config=");
        sb.append(this.$bitmap.getConfig());
        sb.append(", colorSpace=");
        sb.append(this.$bitmap.getColorSpace());
        sb.append(" timeMs=");
        sb.append(this.$timeMs);
        sb.append(", costTime=");
        return lh0.a(System.currentTimeMillis(), this.$timeStart, sb, " ms");
    }
}
