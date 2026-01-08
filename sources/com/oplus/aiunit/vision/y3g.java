package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FileUtils;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class y3g extends Lambda implements Function0<Unit> {
    final /* synthetic */ u0c $flags;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y3g(u0c u0c) {
        super(0);
        this.$flags = u0c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$flags.b(FileUtils.ONE_PB);
    }
}
