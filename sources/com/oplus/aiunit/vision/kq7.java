package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class kq7 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $this_apply;
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kq7(Bitmap bitmap, zp7 zp7) {
        super(0);
        this.$this_apply = bitmap;
        this.this$0 = zp7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getBitmapFromOriginalFile] decode ");
        sb.append(this.$this_apply != null ? "success" : "failed ");
        sb.append(" from file, resPath=");
        sb.append(this.this$0.b.f10117a.b);
        return sb.toString();
    }
}
