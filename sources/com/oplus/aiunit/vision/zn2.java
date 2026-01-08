package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotCoverAnimManager.kt */
/* loaded from: classes8.dex */
public final class zn2 extends Lambda implements Function0<String> {
    final /* synthetic */ do2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zn2(do2 do2) {
        super(0);
        this.this$0 = do2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startPresent] skip, cause isAnimStarted: " + this.this$0.d + ", isAnimFinished: " + this.this$0.e;
    }
}
