package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class tx extends Lambda implements Function0<Unit> {
    final /* synthetic */ px this$0;

    /* compiled from: AiCompositionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Enter Animation Prepared.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tx(px pxVar) {
        super(0);
        this.this$0 = pxVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c("AiCompositionProxy", 3, a.INSTANCE);
        this.this$0.j.complete(Unit.INSTANCE);
    }
}
