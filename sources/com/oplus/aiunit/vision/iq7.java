package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class iq7 extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ Uri $uri;
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iq7(zp7 zp7, Uri uri) {
        super(0);
        this.this$0 = zp7;
        this.$uri = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        boolean booleanValue = ((Boolean) this.this$0.l.getValue()).booleanValue();
        int i = this.this$0.c.f9686a;
        boolean z = booleanValue & (m6m.j(i) && m6m.l(i));
        String J = this.this$0.b.f10117a.J();
        if (J == null) {
            J = "";
        }
        return bl5.h(J, this.$uri, this.this$0.i, z);
    }
}
