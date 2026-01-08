package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class iwa extends Lambda implements Function0<String> {
    final /* synthetic */ d4a $curEffect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iwa(d4a d4a) {
        super(0);
        this.$curEffect = d4a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cancelRep] notify parent exit section, curEffect=" + this.$curEffect;
    }
}
