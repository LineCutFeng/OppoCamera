package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumReloadTask.kt */
/* loaded from: classes8.dex */
public final class th0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ vh0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public th0(int i, vh0 vh0) {
        super(0);
        this.$index = i;
        this.this$0 = vh0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildItemInfoIfNeed index isn't in active range, index: " + this.$index + ", active" + this.this$0.k.j;
    }
}
