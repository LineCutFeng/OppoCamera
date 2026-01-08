package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ColorModelManager.kt */
/* loaded from: classes9.dex */
public final class ok4 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ ColorSpace $colorSpace;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ok4(ColorSpace colorSpace, Bitmap bitmap) {
        super(0);
        this.$colorSpace = colorSpace;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[convertBitmapColor], srcBmp.ColorSpace = ");
        ColorSpace colorSpace = this.$colorSpace;
        sb.append(colorSpace != null ? colorSpace.getName() : null);
        sb.append(", after convert, destBmp.ColorSpace = ");
        sb.append(this.$bitmap.getColorSpace());
        return sb.toString();
    }
}
