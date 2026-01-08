package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifImageDecoder.kt */
/* loaded from: classes10.dex */
public final class y19 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ long $time;
    final /* synthetic */ v19 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y19(long j, Bitmap bitmap, v19 v19) {
        super(0);
        this.$time = j;
        this.$bitmap = bitmap;
        this.this$0 = v19;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("decode GIF cost time = ");
        mu7.b(System.currentTimeMillis(), this.$time, sb, ", size=");
        zgl.a(this.$bitmap, sb, 'x');
        rpb.a(this.$bitmap, sb, ", targetSize=");
        sb.append(this.this$0.f11065a);
        return sb.toString();
    }
}
