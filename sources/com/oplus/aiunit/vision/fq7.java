package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class fq7 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $quickCache;
    final /* synthetic */ long $startTime;
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fq7(Bitmap bitmap, zp7 zp7, long j) {
        super(0);
        this.$quickCache = bitmap;
        this.this$0 = zp7;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder a2 = yxh.a("[getBitmapFromDiskCacheIfPermitted] decode ", this.$quickCache != null ? "success" : "failed ", " from quickCache, resPath=");
        a2.append(this.this$0.b.f10117a.b);
        a2.append(", cost time=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, a2);
    }
}
