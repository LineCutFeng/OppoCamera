package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiVM.kt */
/* loaded from: classes10.dex */
public final class te extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ int $height;
    final /* synthetic */ int $responseCode;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public te(Bitmap bitmap, int i, int i2, int i3) {
        super(0);
        this.$bitmap = bitmap;
        this.$width = i;
        this.$height = i2;
        this.$responseCode = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onBitmapReceive] bitmap.isRecycled: " + this.$bitmap.isRecycled() + ", width: " + this.$width + ", height: " + this.$height + ", responseCode: " + this.$responseCode;
    }
}
