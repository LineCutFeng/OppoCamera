package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProgressBarManager.kt */
/* loaded from: classes10.dex */
public final class i4 extends Lambda implements Function0<String> {
    final /* synthetic */ e4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i4(e4 e4Var) {
        super(0);
        this.this$0 = e4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q15.a(new StringBuilder("startLoading["), this.this$0.f, ']');
    }
}
