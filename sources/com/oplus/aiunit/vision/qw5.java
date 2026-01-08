package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DropEventProxy.kt */
/* loaded from: classes8.dex */
public final class qw5 extends Lambda implements Function0<String> {
    final /* synthetic */ SecurityException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qw5(SecurityException securityException) {
        super(0);
        this.$e = securityException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "request permission failed in filterData() func. " + this.$e;
    }
}
