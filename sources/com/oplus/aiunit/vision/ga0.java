package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdReadUtil.kt */
/* loaded from: classes10.dex */
public final class ga0 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ int $originHeight;
    final /* synthetic */ int $originWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ga0(int i, int i2, Bitmap bitmap) {
        super(0);
        this.$originWidth = i;
        this.$originHeight = i2;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getDownSampledBitmapV2]  originSize:[");
        sb.append(this.$originWidth);
        sb.append(", ");
        sb.append(this.$originHeight);
        sb.append("], afterSize:[");
        Bitmap bitmap = this.$bitmap;
        Integer num = null;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb.append(", ");
        Bitmap bitmap2 = this.$bitmap;
        if (bitmap2 != null) {
            num = Integer.valueOf(bitmap2.getHeight());
        }
        return wr3.b(sb, num, ']');
    }
}
