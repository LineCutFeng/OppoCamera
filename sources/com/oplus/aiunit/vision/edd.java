package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiThumbnailTask.kt */
/* loaded from: classes8.dex */
public final class edd extends Lambda implements Function0<String> {
    final /* synthetic */ kdd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public edd(kdd kdd) {
        super(0);
        this.this$0 = kdd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "clearSubTasks:count=" + this.this$0.j().size() + ' ' + this.this$0.hashCode();
    }
}
