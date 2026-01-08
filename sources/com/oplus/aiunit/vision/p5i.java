package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProcessingUIController.kt */
/* loaded from: classes10.dex */
public final class p5i extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bmp;
    final /* synthetic */ RectF $cropRatio;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p5i(Bitmap bitmap, RectF rectF) {
        super(0);
        this.$bmp = bitmap;
        this.$cropRatio = rectF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "endComposition. invalid params bmp=" + this.$bmp + ", cropRatio=" + this.$cropRatio + ". finished.";
    }
}
