package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class t00 extends Lambda implements Function0<Unit> {
    final /* synthetic */ sz this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t00(sz szVar) {
        super(0);
        this.this$0 = szVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        gc gcVar = this.this$0.F;
        if (gcVar != null) {
            gcVar.a();
        }
    }
}
