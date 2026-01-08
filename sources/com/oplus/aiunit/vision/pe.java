package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiVM.kt */
/* loaded from: classes10.dex */
public final class pe extends Lambda implements Function0<String> {
    final /* synthetic */ be $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pe(be beVar) {
        super(0);
        this.$arg = beVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyGenerateImageSuccess] hasModified=" + this.$arg.l;
    }
}
