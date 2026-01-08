package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HttpDnsCore.kt */
/* loaded from: classes6.dex */
public final class t0a extends Lambda implements Function0<Boolean> {
    final /* synthetic */ boolean $force;
    final /* synthetic */ s0a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t0a(s0a s0a, boolean z) {
        super(0);
        this.this$0 = s0a;
        this.$force = z;
    }

    /* Return type fixed from 'boolean' to match base method */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, java.lang.Boolean] */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        if (this.$force) {
            return this.this$0.f9709a.d();
        }
        if (this.this$0.f9709a.c()) {
            return this.this$0.f9709a.d();
        }
        return null;
    }
}
