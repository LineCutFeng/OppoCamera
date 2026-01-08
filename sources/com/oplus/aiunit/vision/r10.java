package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class r10 extends Lambda implements Function0<String> {
    final /* synthetic */ z1b $config;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r10(z1b z1b) {
        super(0);
        this.$config = z1b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[copyInnerStyle] microBitMap save failed,dir->" + this.$config.a();
    }
}
