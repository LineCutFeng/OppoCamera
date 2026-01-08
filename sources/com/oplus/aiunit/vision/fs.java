package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcVerifyHelper.kt */
/* loaded from: classes9.dex */
public final class fs extends Lambda implements Function0<String> {
    final /* synthetic */ int $resultCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fs(int i) {
        super(0);
        this.$resultCode = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleAcVerifyResult] resultCode : " + this.$resultCode;
    }
}
