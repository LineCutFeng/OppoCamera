package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class qq7 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $it;
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qq7(Bitmap bitmap, zp7 zp7) {
        super(0);
        this.$it = bitmap;
        this.this$0 = zp7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<requestSource> got bitmap from disk cache, bmpWidth=");
        mqa.a(this.$it, sb, ", bmpHeight=");
        rpb.a(this.$it, sb, " resPath=");
        sb.append(this.this$0.b.f10117a.b);
        return sb.toString();
    }
}
