package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurVM.kt */
/* loaded from: classes10.dex */
public final class q82 extends Lambda implements Function0<String> {
    final /* synthetic */ t72 $params;
    final /* synthetic */ int $progress;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q82(t72 t72, int i) {
        super(0);
        this.$params = t72;
        this.$progress = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyUpdateBlur] params: " + this.$params + ", progress: " + this.$progress;
    }
}
