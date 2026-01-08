package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.cpj;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SecurityShareHelper.kt */
/* loaded from: classes8.dex */
public final class dpj extends Lambda implements Function0<cpj.a> {
    final /* synthetic */ cpj this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dpj(cpj cpj) {
        super(0);
        this.this$0 = cpj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final cpj.a invoke() {
        cpj cpj = this.this$0;
        return new cpj.a(cpj.f2944a.getMainLooper());
    }
}
