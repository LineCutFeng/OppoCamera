package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d07;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxHandlerThread.kt */
/* loaded from: classes8.dex */
public final class ti9 extends Lambda implements Function0<xj9> {
    final /* synthetic */ d07.a $sharedEgl;
    final /* synthetic */ vj9 $sharedResources;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ti9(d07.a aVar, vj9 vj9) {
        super(0);
        this.$sharedEgl = aVar;
        this.$sharedResources = vj9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final xj9 invoke() {
        int i = xj9.J;
        return new yj9(this.$sharedEgl, this.$sharedResources);
    }
}
