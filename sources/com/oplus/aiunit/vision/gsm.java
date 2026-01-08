package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class gsm extends Lambda implements Function0<ipm> {
    final /* synthetic */ orm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gsm(orm orm) {
        super(0);
        this.this$0 = orm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ipm invoke() {
        zri zri = this.this$0.m;
        if (zri != null) {
            return zri.s;
        }
        return null;
    }
}
