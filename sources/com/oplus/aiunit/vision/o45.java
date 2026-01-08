package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataModelGateway.kt */
/* loaded from: classes9.dex */
public final class o45 extends Lambda implements Function0<String> {
    final /* synthetic */ o9e $onContentChangedListener;
    final /* synthetic */ m45<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o45(m45<Object> m45, o9e o9e) {
        super(0);
        this.this$0 = m45;
        this.$onContentChangedListener = o9e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[unregisterContentChangedListener] unregister listener, id:" + this.this$0.f7031a + ", listener:" + this.$onContentChangedListener;
    }
}
