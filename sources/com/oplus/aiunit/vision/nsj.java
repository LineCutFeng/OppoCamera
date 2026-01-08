package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionData.kt */
/* loaded from: classes8.dex */
public final class nsj extends Lambda implements Function0<String> {
    final /* synthetic */ lsj<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nsj(lsj<Object> lsj) {
        super(0);
        this.this$0 = lsj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "submit count:" + this.this$0.e.size();
    }
}
