package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorManagementAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class lk4 extends Lambda implements Function0<String> {
    final /* synthetic */ ColorSpace $bitmapColorSpace;
    final /* synthetic */ Bitmap $targetBitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lk4(ColorSpace colorSpace, Bitmap bitmap) {
        super(0);
        this.$bitmapColorSpace = colorSpace;
        this.$targetBitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[convertBitmapPixels], srcBmp.ColorSpace = ");
        ColorSpace colorSpace = this.$bitmapColorSpace;
        sb.append(colorSpace != null ? colorSpace.getName() : null);
        sb.append(", after convert, destBmp.ColorSpace = ");
        sb.append(this.$targetBitmap.getColorSpace());
        return sb.toString();
    }
}
