package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperationEndActionsHandler.kt */
/* loaded from: classes11.dex */
public final class gge extends Lambda implements Function0<String> {
    final /* synthetic */ hge this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gge(hge hge) {
        super(0);
        this.this$0 = hge;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addAction] after adding, size=" + this.this$0.f5057a.size();
    }
}
