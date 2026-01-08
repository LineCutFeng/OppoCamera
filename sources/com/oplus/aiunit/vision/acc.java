package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MateriaDownloadLoader.kt */
/* loaded from: classes9.dex */
public final class acc extends Lambda implements Function0<String> {
    final /* synthetic */ zbc $listener;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public acc(zbc zbc) {
        super(0);
        this.$listener = zbc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addDownloadListener] styleId: " + this.$listener.f12920a;
    }
}
