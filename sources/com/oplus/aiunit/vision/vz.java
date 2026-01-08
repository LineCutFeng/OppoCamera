package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class vz extends Lambda implements Function0<Unit> {
    final /* synthetic */ ie7 $arg;
    final /* synthetic */ sz this$0;

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelRep] exec->onExitPage";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vz(ie7 ie7, sz szVar) {
        super(0);
        this.$arg = ie7;
        this.this$0 = szVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        int i = 3;
        kg8.c("AiCompositionVM", 3, a.INSTANCE);
        boolean z = true;
        this.$arg.a(false, true);
        if (!rz.f9698a) {
            cz czVar = this.this$0.m;
            if (czVar == null || !s58.G(czVar)) {
                z = false;
            }
            i = z ? 0 : 2;
        }
        sz.q(this.this$0, i);
    }
}
