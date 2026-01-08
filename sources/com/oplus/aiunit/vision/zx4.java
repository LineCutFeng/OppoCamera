package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreateOliveTask.kt */
/* loaded from: classes10.dex */
public final class zx4 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zx4(Bitmap bitmap) {
        super(0);
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[processUhdr] gainBitmap = " + this.$bitmap.getGainmap();
    }
}
