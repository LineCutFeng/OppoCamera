package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FrameBitmapPool.kt */
/* loaded from: classes9.dex */
public final class y58 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y58(Bitmap bitmap) {
        super(0);
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[recycle] bitmap: " + this.$bitmap;
    }
}
