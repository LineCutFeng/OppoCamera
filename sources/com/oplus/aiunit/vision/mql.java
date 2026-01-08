package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class mql extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $ex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mql(Throwable th) {
        super(0);
        this.$ex = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initPickedTabViewsIfNeed] bottomTabPickedViewSub inflate failed: " + this.$ex;
    }
}
