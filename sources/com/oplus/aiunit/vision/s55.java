package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataSessionImpl.kt */
/* loaded from: classes9.dex */
public final class s55 extends Lambda implements Function0<String> {
    final /* synthetic */ p55<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s55(p55<Object> p55) {
        super(0);
        this.this$0 = p55;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[unregisterContentChangedListener] unregister listener failed cause:data session is closed, dataKey:" + this.this$0.getId();
    }
}
