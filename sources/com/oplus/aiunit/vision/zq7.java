package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureHelper.kt */
/* loaded from: classes8.dex */
public final class zq7 extends Lambda implements Function0<String> {
    final /* synthetic */ StringBuilder $logBuilder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zq7(StringBuilder sb) {
        super(0);
        this.$logBuilder = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[validateContentValuesFields] unrecognized key: [" + ((Object) this.$logBuilder) + "], drop it.";
    }
}
