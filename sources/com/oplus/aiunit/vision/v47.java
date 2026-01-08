package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f47;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class v47 extends Lambda implements Function0<String> {
    final /* synthetic */ f47.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v47(f47.b bVar) {
        super(0);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[performSegment] executingSegmentUsage = " + this.this$0.h;
    }
}
