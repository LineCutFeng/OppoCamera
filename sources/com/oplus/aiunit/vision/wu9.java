package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeaderTipScrollBehavior.kt */
/* loaded from: classes10.dex */
public final class wu9 extends Lambda implements Function0<String> {
    final /* synthetic */ HeaderTipScrollBehavior this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wu9(HeaderTipScrollBehavior headerTipScrollBehavior) {
        super(0);
        this.this$0 = headerTipScrollBehavior;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initView: not found lifecycleOwner appBar=" + this.this$0.k;
    }
}
