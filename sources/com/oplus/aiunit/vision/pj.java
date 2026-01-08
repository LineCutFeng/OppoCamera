package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayerDrawable.kt */
/* loaded from: classes8.dex */
public final class pj extends Lambda implements Function0<String> {
    final /* synthetic */ Long $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pj(Long l) {
        super(0);
        this.$value = l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setPreparePosition] preparePosition = " + this.$value;
    }
}
