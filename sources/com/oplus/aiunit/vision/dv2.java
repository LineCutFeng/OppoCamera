package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheRouter.kt */
/* loaded from: classes9.dex */
public final class dv2 extends Lambda implements Function0<String> {
    final /* synthetic */ mv2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dv2(mv2 mv2) {
        super(0);
        this.this$0 = mv2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearAllCache, ramCacheCount:" + this.this$0.d().e() + ", diskCacheCount:" + this.this$0.c().e() + ", " + this.this$0.f;
    }
}
