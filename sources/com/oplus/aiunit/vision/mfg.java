package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Typography;

/* compiled from: PhotoModule.kt */
/* loaded from: classes9.dex */
public final class mfg extends Lambda implements Function0<String> {
    final /* synthetic */ jr4 $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mfg(jr4 jr4) {
        super(0);
        this.$result = jr4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initAuth] Gallery Auth Fail: <" + this.$result + Typography.greater;
    }
}
