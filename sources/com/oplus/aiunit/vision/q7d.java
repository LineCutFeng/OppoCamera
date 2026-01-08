package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicVM.kt */
/* loaded from: classes10.dex */
public final class q7d extends Lambda implements Function0<String> {
    final /* synthetic */ Object[] $args;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q7d(Object[] objArr) {
        super(0);
        this.$args = objArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gx2.a(new StringBuilder("[onPreviewAreaSizeRequested] "), this.$args[0], " not Boolean");
    }
}
