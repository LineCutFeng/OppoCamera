package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class u2 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $refBitmap;
    final /* synthetic */ w15 $verifiedFace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u2(Bitmap bitmap, w15 w15) {
        super(0);
        this.$refBitmap = bitmap;
        this.$verifiedFace = w15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("recognizeFaces: crop ref picture, w = ");
        Bitmap bitmap = this.$refBitmap;
        Integer num = null;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb.append(" , h = ");
        Bitmap bitmap2 = this.$refBitmap;
        if (bitmap2 != null) {
            num = Integer.valueOf(bitmap2.getHeight());
        }
        sb.append(num);
        sb.append(" , rect = ");
        sb.append(this.$verifiedFace.b);
        return sb.toString();
    }
}
