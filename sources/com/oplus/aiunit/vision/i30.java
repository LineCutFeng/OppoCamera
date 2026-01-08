package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class i30 extends Lambda implements Function0<String> {
    final /* synthetic */ long $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i30(long j) {
        super(0);
        this.$size = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[readByteArray] failed! file invalid size=" + this.$size;
    }
}
