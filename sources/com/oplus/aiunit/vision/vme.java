package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class vme extends Lambda implements Function0<String> {
    final /* synthetic */ opd $dataSource;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vme(opd opd) {
        super(0);
        this.$dataSource = opd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getRealCoverTime] not edit, use file coverTime=" + this.$dataSource.f.i;
    }
}
