package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class i9o extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i9o(long j) {
        super(0);
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(System.currentTimeMillis(), this.$start, new StringBuilder("decodeOriginal. Successful. consume="));
    }
}
