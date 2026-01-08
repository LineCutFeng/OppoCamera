package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthClassifyClientApi.kt */
/* loaded from: classes9.dex */
public final class lv9 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lv9(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isNewerVersion error : " + this.$it;
    }
}
