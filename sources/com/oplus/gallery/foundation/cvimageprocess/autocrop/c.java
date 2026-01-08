package com.oplus.gallery.foundation.cvimageprocess.autocrop;

import android.graphics.Rect;
import com.oplus.aiunit.vision.edo;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoCropImpl.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ int $bitmapHeight;
    final /* synthetic */ int $bitmapWidth;
    final /* synthetic */ Rect[] $result;
    final /* synthetic */ long $startTime;
    final /* synthetic */ CropRatio[] $targetRatios;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j, int i, int i2, CropRatio[] cropRatioArr, Rect[] rectArr) {
        super(0);
        this.$startTime = j;
        this.$bitmapWidth = i;
        this.$bitmapHeight = i2;
        this.$targetRatios = cropRatioArr;
        this.$result = rectArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getCropRectInternal. cost=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", bitmapWH:");
        sb.append(this.$bitmapWidth);
        sb.append('x');
        sb.append(this.$bitmapHeight);
        sb.append(", ");
        sb.append(a.C0762a.a(this.$targetRatios, this.$result));
        return sb.toString();
    }
}
