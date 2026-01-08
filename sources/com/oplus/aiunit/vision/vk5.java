package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DiskCacheImpl.kt */
/* loaded from: classes9.dex */
public final class vk5 extends Lambda implements Function0<String> {
    final /* synthetic */ xk5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vk5(xk5 xk5) {
        super(0);
        this.this$0 = xk5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str = xk5.k;
        String valueOf = String.valueOf(this.this$0.hashCode());
        StringBuilder sb = new StringBuilder();
        sb.append(xk5.k);
        return vdo.a(sb, tt7.c, valueOf);
    }
}
