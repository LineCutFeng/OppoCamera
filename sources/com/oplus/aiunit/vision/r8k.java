package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareSessionImpl.kt */
/* loaded from: classes9.dex */
public final class r8k extends Lambda implements Function0<String> {
    final /* synthetic */ Object $data;
    final /* synthetic */ p8k this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r8k(p8k p8k, Object obj) {
        super(0);
        this.this$0 = p8k;
        this.$data = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[uploadPayload] upload pay load failed, cause:share session closed, id:" + this.this$0.f8383a + ", data:" + this.$data;
    }
}
