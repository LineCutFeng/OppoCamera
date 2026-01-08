package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FaceCacheRequest.kt */
/* loaded from: classes8.dex */
public final class cn7 extends Lambda implements Function0<String> {
    final /* synthetic */ dn7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cn7(dn7 dn7) {
        super(0);
        this.this$0 = dn7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "call. localItem is null. skip. path=" + this.this$0.d.b;
    }
}
