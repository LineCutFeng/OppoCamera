package com.oplus.gallery.foundation.cvimageprocess.autocrop;

import android.graphics.Rect;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoCropImpl.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ int $bitmapHeight;
    final /* synthetic */ int $bitmapWidth;
    final /* synthetic */ Rect[] $result;
    final /* synthetic */ CropRatio[] $targetRatios;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i, int i2, CropRatio[] cropRatioArr, Rect[] rectArr) {
        super(0);
        this.$bitmapWidth = i;
        this.$bitmapHeight = i2;
        this.$targetRatios = cropRatioArr;
        this.$result = rectArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getCropRectInternal. result error. bitmapWH:" + this.$bitmapWidth + 'x' + this.$bitmapHeight + ", " + a.C0762a.a(this.$targetRatios, this.$result);
    }
}
