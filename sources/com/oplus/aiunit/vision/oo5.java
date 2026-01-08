package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpSearchSyncHelper.kt */
/* loaded from: classes9.dex */
public final class oo5 extends Lambda implements Function0<String> {
    final /* synthetic */ int $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oo5(int i) {
        super(0);
        this.$type = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "handleMessage type:" + this.$type;
    }
}
