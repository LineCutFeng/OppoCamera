package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UrisViewAction.kt */
/* loaded from: classes8.dex */
public final class a8n extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a8n(Throwable th) {
        super(0);
        this.$e = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return hb5.b(this.$e, new StringBuilder("loadBucketWithContentUri, run exception : "));
    }
}
