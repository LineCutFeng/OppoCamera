package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetReloadTask.kt */
/* loaded from: classes8.dex */
public final class yi0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ bj0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yi0(int i, bj0 bj0) {
        super(0);
        this.$index = i;
        this.this$0 = bj0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildItemInfoIfNeed index isn't in active range, index: " + this.$index + ", active" + this.this$0.k.j;
    }
}
