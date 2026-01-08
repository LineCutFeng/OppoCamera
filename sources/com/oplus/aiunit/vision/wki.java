package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleHeadViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class wki extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $show;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wki(boolean z) {
        super(0);
        this.$show = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateHeaderVisibility: show=" + this.$show;
    }
}
