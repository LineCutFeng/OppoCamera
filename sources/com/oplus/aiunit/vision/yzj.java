package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class yzj extends Lambda implements Function0<String> {
    final /* synthetic */ int $extra;
    final /* synthetic */ int $what;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yzj(int i, int i2) {
        super(0);
        this.$what = i;
        this.$extra = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyOnInfoChanged] what=" + this.$what + ",extra=" + this.$extra;
    }
}
