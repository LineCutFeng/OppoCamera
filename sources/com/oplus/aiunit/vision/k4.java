package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class k4 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ y15 $cvFaceInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k4(Bitmap bitmap, y15 y15) {
        super(0);
        this.$bitmap = bitmap;
        this.$cvFaceInfo = y15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("convertCvFaceInfoList: get optimized pic, w = ");
        mqa.a(this.$bitmap, sb, " , h = ");
        rpb.a(this.$bitmap, sb, " , colorspace = ");
        sb.append(this.$bitmap.getColorSpace());
        sb.append(" rect = ");
        sb.append(this.$cvFaceInfo.b);
        return sb.toString();
    }
}
