package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProgressManager.kt */
/* loaded from: classes8.dex */
public final class t6i extends Lambda implements Function0<String> {
    final /* synthetic */ String $flag;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t6i(String str) {
        super(0);
        this.$flag = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addFlag flag:" + this.$flag;
    }
}
