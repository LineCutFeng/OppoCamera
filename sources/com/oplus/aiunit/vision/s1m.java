package com.oplus.aiunit.vision;

import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class s1m extends Lambda implements Function0<AccessibilityManager> {
    final /* synthetic */ r1m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s1m(r1m r1m) {
        super(0);
        this.this$0 = r1m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final AccessibilityManager invoke() {
        return (AccessibilityManager) this.this$0.c.f5749a.getContext().getSystemService(AccessibilityManager.class);
    }
}
