package com.oplus.aiunit.vision;

import android.media.ImageWriter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxImageWriterFrameBufferPool.kt */
/* loaded from: classes8.dex */
public final class ij9 extends Lambda implements Function0<String> {
    final /* synthetic */ jj9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ij9(jj9 jj9) {
        super(0);
        this.this$0 = jj9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ImageWriter imageWriter = this.this$0.b;
        return "[obtain] " + imageWriter + " dequeueInputImage failed";
    }
}
