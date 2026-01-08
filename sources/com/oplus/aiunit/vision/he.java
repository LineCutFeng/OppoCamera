package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiVM.kt */
/* loaded from: classes10.dex */
public final class he extends Lambda implements Function0<String> {
    final /* synthetic */ be $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public he(be beVar) {
        super(0);
        this.$arg = beVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[update change ui config] arg: isFirstConfigChanged = " + this.$arg.i + ", isConfigChanged = " + this.$arg.j;
    }
}
