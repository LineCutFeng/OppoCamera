package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapResizeHelper.kt */
/* loaded from: classes8.dex */
public final class vq7 extends Lambda implements Function0<String> {
    final /* synthetic */ int $maxLength;
    final /* synthetic */ BitmapFactory.Options $options;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vq7(int i, BitmapFactory.Options options) {
        super(0);
        this.$maxLength = i;
        this.$options = options;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<shouldResizeBitmap> maxLength: " + this.$maxLength + ", options width: " + this.$options.outWidth + ", options height: " + this.$options.outHeight;
    }
}
