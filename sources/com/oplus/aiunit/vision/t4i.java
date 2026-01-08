package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProXDRProcessorImpl.kt */
/* loaded from: classes10.dex */
public final class t4i extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSdkSupport;
    final /* synthetic */ boolean $isSupport;
    final /* synthetic */ boolean $resourceDirSupport;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t4i(boolean z, boolean z2, boolean z3) {
        super(0);
        this.$isSupport = z;
        this.$isSdkSupport = z2;
        this.$resourceDirSupport = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isSupport] isSupport = " + this.$isSupport + ", isSdkSupport =" + this.$isSdkSupport + ", resourceDirSupport = " + this.$resourceDirSupport;
    }
}
