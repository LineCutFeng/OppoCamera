package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoSliceRetriever.kt */
/* loaded from: classes8.dex */
public final class zhn extends Lambda implements Function0<String> {
    final /* synthetic */ xhn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zhn(xhn xhn) {
        super(0);
        this.this$0 = xhn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String fue = this.this$0.c.b.toString();
        Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
        return fue;
    }
}
