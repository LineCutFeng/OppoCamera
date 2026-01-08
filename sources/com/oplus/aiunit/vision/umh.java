package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreloadTask.kt */
/* loaded from: classes10.dex */
public final class umh extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public umh(long j) {
        super(0);
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lh0.a(System.currentTimeMillis(), this.$start, new StringBuilder("loadThumbnail, cost time:"), "ms");
    }
}
