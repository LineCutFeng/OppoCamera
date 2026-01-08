package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageCacheRequest.kt */
/* loaded from: classes8.dex */
public final class rra extends Lambda implements Function0<String> {
    final /* synthetic */ pra this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rra(pra pra) {
        super(0);
        this.this$0 = pra;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadFromCache failed " + ((String) this.this$0.k.getValue());
    }
}
