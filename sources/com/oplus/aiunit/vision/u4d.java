package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.k7d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicEffector.kt */
/* loaded from: classes10.dex */
public final class u4d extends Lambda implements Function0<String> {
    final /* synthetic */ k7d.a $operationModeStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u4d(k7d.a aVar) {
        super(0);
        this.$operationModeStatus = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startBrush]: operationModeStatus=" + this.$operationModeStatus;
    }
}
