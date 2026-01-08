package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class rj6 extends Lambda implements Function0<String> {
    final /* synthetic */ ni6 $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rj6(ni6 ni6) {
        super(0);
        this.$this_run = ni6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initAutoResolutionOptimizationTask] needAutoExecType=" + this.$this_run.P;
    }
}
