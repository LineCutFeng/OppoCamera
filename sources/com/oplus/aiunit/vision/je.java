package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiVM.kt */
/* loaded from: classes10.dex */
public final class je extends Lambda implements Function0<String> {
    final /* synthetic */ be $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public je(be beVar) {
        super(0);
        this.$arg = beVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[render end] paintViewScale: " + this.$arg.h + '}';
    }
}
