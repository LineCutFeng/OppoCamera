package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetails.kt */
/* loaded from: classes7.dex */
public final class ynf extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ xmf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ynf(xmf xmf) {
        super(1);
        this.this$0 = xmf;
    }

    @Override // kotlin.jvm.functions.Function1
    public final void invoke(Object obj) {
        xmf xmf = this.this$0;
        jae jae = xmf.g;
        if (jae != null) {
            jae.a(xmf);
        }
    }
}
