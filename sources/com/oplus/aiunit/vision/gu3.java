package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncSupplier.kt */
/* loaded from: classes9.dex */
public final class gu3 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ fu3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gu3(fu3 fu3, Throwable th) {
        super(0);
        this.this$0 = fu3;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createInstanceFromType " + this.this$0.b + " failed, but may not a bug, error: " + this.$it;
    }
}
