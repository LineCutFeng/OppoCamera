package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class py extends Lambda implements Function1<d4a, Unit> {
    final /* synthetic */ px this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public py(px pxVar) {
        super(1);
        this.this$0 = pxVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
        invoke(d4a);
        return Unit.INSTANCE;
    }

    public final void invoke(d4a d4a) {
        px.a(this.this$0);
    }
}
