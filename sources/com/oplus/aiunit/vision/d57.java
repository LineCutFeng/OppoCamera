package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class d57 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isEliminateAllPasserby;
    final /* synthetic */ u17 $path;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d57(u17 u17, boolean z) {
        super(0);
        this.$path = u17;
        this.$isEliminateAllPasserby = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "postRequestEliminate: path=" + this.$path + ", isEliminateAllPasserby=" + this.$isEliminateAllPasserby;
    }
}
