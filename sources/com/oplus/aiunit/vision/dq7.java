package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class dq7 extends Lambda implements Function0<String> {
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dq7(zp7 zp7) {
        super(0);
        this.this$0 = zp7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getBitmapFromDiskCacheIfPermitted] cancel get from disk cache, resPath=" + this.this$0.b.f10117a.b;
    }
}
