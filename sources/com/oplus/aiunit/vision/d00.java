package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class d00 extends Lambda implements Function0<Unit> {
    final /* synthetic */ cz $result;
    final /* synthetic */ sz this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d00(cz czVar, sz szVar) {
        super(0);
        this.$result = czVar;
        this.this$0 = szVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.b("AiCompositionVM", 3, "on algo result of " + this.$result);
        k8i<cz> k8i = this.this$0.p;
        if (k8i != null) {
            k8i.a(this.$result);
        }
    }
}
