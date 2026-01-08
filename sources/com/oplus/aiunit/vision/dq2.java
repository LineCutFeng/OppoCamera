package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class dq2 extends Lambda implements Function0<String> {
    final /* synthetic */ wp2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dq2(wp2 wp2) {
        super(0);
        this.this$0 = wp2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<notifyQuitFastCaptureBrowsingIfNeeded> is support quick public: " + ((Boolean) this.this$0.h.getValue()).booleanValue() + ", has notify: " + this.this$0.g;
    }
}
