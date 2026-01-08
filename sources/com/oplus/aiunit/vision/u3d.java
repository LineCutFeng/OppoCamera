package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModuleAccessAbilityImp.kt */
/* loaded from: classes6.dex */
public final class u3d extends Lambda implements Function0<String> {
    final /* synthetic */ String $topic;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u3d(String str) {
        super(0);
        this.$topic = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("[processCallCrossModule] topic not found: ["), this.$topic, "], null will be rtn.");
    }
}
