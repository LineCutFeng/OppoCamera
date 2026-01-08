package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingRequestObserver.kt */
/* loaded from: classes10.dex */
public final class f70 extends Lambda implements Function0<String> {
    final /* synthetic */ d4a $effectUsage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f70(d4a d4a) {
        super(0);
        this.$effectUsage = d4a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifyUsageChanged, pass cause duplicate effect, " + this.$effectUsage.c().b();
    }
}
