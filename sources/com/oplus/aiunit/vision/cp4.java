package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConciseMaskTipsActivity.kt */
/* loaded from: classes8.dex */
public final class cp4 extends Lambda implements Function0<String> {
    final /* synthetic */ String $tips;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cp4(String str) {
        super(0);
        this.$tips = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onHandleRemoteMessage] setTips, tips=" + this.$tips;
    }
}
