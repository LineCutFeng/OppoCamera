package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class jq7 extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ Uri $uri;
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jq7(zp7 zp7, Uri uri) {
        super(0);
        this.this$0 = zp7;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        String J = this.this$0.b.f10117a.J();
        if (J == null) {
            J = "";
        }
        return bl5.f(this.$uri, J);
    }
}
