package com.oplus.aiunit.vision;

import java.net.SocketTimeoutException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class wp3 extends Lambda implements Function0<String> {
    final /* synthetic */ SocketTimeoutException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wp3(SocketTimeoutException socketTimeoutException) {
        super(0);
        this.$e = socketTimeoutException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestCloud] request cloud timeout! e=" + this.$e;
    }
}
