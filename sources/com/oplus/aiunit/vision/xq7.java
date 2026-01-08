package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureHelper.kt */
/* loaded from: classes8.dex */
public final class xq7 extends Lambda implements Function0<String> {
    final /* synthetic */ String $extraMsg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xq7(String str) {
        super(0);
        this.$extraMsg = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[convertColumnExtraMsg] retrieve extraMsg from cvs finished: " + this.$extraMsg;
    }
}
