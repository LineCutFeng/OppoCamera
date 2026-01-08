package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: StatHandler.kt */
/* loaded from: classes6.dex */
public final class d7l extends Lambda implements Function0<String> {
    final /* synthetic */ f7l this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d7l(f7l f7l) {
        super(0);
        this.this$0 = f7l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return this.this$0.c.getPackageName();
    }
}
