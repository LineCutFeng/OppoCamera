package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class pp3 extends Lambda implements Function0<String> {
    final /* synthetic */ String $requestId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pp3(String str) {
        super(0);
        this.$requestId = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestCloud] start requestToken, requestID=" + this.$requestId;
    }
}
