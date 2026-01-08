package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabConfig.kt */
/* loaded from: classes10.dex */
public final class tdm extends Lambda implements Function0<String> {
    final /* synthetic */ glb $config;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tdm(glb glb) {
        super(0);
        this.$config = glb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "generatePickedDayLayoutConfig config:" + this.$config.a();
    }
}
