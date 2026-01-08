package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class nyd extends Lambda implements Function0<Boolean> {
    final /* synthetic */ zxd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nyd(zxd zxd) {
        super(0);
        this.this$0 = zxd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((Boolean) this.this$0.m.getValue()).booleanValue() || this.this$0.j() || ((Boolean) this.this$0.o.getValue()).booleanValue() || ((Boolean) this.this$0.p.getValue()).booleanValue() || ((Boolean) this.this$0.q.getValue()).booleanValue() || ((Boolean) this.this$0.r.getValue()).booleanValue());
    }
}
