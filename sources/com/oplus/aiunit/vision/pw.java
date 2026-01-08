package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiAssistantSection.kt */
/* loaded from: classes10.dex */
public final class pw extends Lambda implements Function0<String> {
    final /* synthetic */ int $autoSelectStrategy;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pw(int i) {
        super(0);
        this.$autoSelectStrategy = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[autoSelectIfNeed] inputStrategy not in AIMenuList! autoSelect skip. strategy=" + this.$autoSelectStrategy;
    }
}
