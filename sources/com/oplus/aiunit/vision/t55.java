package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataSessionImpl.kt */
/* loaded from: classes9.dex */
public final class t55 extends Lambda implements Function0<String> {
    final /* synthetic */ q9e $onContentChangedListener;
    final /* synthetic */ p55<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t55(p55<Object> p55, q9e q9e) {
        super(0);
        this.this$0 = p55;
        this.$onContentChangedListener = q9e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[unregisterContentChangedListener] unregister listener, dataKey:" + this.this$0.getId() + ", listener:" + this.$onContentChangedListener;
    }
}
