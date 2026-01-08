package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnsFrameExtractor.kt */
/* loaded from: classes8.dex */
public final class fsb extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bmp;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fsb(Bitmap bitmap, long j) {
        super(0);
        this.$bmp = bitmap;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("extractFrame cacheBitmap exist, wh=[");
        zgl.a(this.$bmp, sb, FileHighlighter.PARAMS_DIVIDER);
        rpb.a(this.$bmp, sb, "] costTime=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
