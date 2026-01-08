package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ull;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EventDispatcher.kt */
/* loaded from: classes8.dex */
public final class jml extends Lambda implements Function0<ull.a> {
    final /* synthetic */ ull this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jml(ull ull) {
        super(0);
        this.this$0 = ull;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ull.a invoke() {
        return this.this$0.b.poll();
    }
}
