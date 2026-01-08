package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class e7 extends Lambda implements Function0<String> {
    final /* synthetic */ y15 $it;
    final /* synthetic */ Bitmap $mainBitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e7(Bitmap bitmap, y15 y15) {
        super(0);
        this.$mainBitmap = bitmap;
        this.$it = y15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("corpMainFaces: crop main picture, w = ");
        Bitmap bitmap = this.$mainBitmap;
        Integer num = null;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb.append(" , h = ");
        Bitmap bitmap2 = this.$mainBitmap;
        if (bitmap2 != null) {
            num = Integer.valueOf(bitmap2.getHeight());
        }
        sb.append(num);
        sb.append(" , rect = ");
        sb.append(this.$it.b);
        return sb.toString();
    }
}
