package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetails.kt */
/* loaded from: classes7.dex */
public final class anf extends Lambda implements Function0<String> {
    final /* synthetic */ xmf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public anf(xmf xmf) {
        super(0);
        this.this$0 = xmf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getItemDate> dateTakenInMs is zero: " + this.this$0.e.b;
    }
}
