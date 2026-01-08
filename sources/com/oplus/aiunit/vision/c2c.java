package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LruBitmapPool.kt */
/* loaded from: classes8.dex */
public final class c2c extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ y1c<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c2c(Bitmap bitmap, y1c<Object> y1c) {
        super(0);
        this.$bitmap = bitmap;
        this.this$0 = y1c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cfi.a("put:size=", this.$bitmap.getByteCount(), ",memorySize=", this.this$0.c);
    }
}
