package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OpenInSystemPlayerHelper.kt */
/* loaded from: classes8.dex */
public final class dde extends Lambda implements Function0<String> {
    final /* synthetic */ Boolean $isCloudSupport;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dde(Boolean bool) {
        super(0);
        this.$isCloudSupport = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isSystemPlayerEntrySupportCloud] isCloudSupport:" + this.$isCloudSupport;
    }
}
