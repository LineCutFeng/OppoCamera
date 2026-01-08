package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class ja9 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $outImage;
    final /* synthetic */ long $processTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ja9(Bitmap bitmap, long j) {
        super(0);
        this.$outImage = bitmap;
        this.$processTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<processImageData> , outData.size=");
        Bitmap bitmap = this.$outImage;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getAllocationByteCount()) : null);
        sb.append(", cost time=");
        long j = this.$processTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
