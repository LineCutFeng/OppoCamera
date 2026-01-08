package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiThumbnailTask.kt */
/* loaded from: classes8.dex */
public final class gdd extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ kdd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gdd(int i, kdd kdd) {
        super(0);
        this.$index = i;
        this.this$0 = kdd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "call: index=" + this.$index + ",cancel task " + this.this$0.hashCode();
    }
}
