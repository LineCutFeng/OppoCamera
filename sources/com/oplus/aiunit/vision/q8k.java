package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareSessionImpl.kt */
/* loaded from: classes9.dex */
public final class q8k extends Lambda implements Function0<String> {
    final /* synthetic */ Object $data;
    final /* synthetic */ p8k this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q8k(Object obj, p8k p8k) {
        super(0);
        this.$data = obj;
        this.this$0 = p8k;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[uploadPayload] upload pay load, data:" + this.$data + ", id:" + this.this$0.f8383a;
    }
}
