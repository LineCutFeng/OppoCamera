package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.b4a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class jy extends Lambda implements Function1<b4a, Unit> {
    final /* synthetic */ px this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jy(px pxVar) {
        super(1);
        this.this$0 = pxVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b4a b4a) {
        invoke(b4a);
        return Unit.INSTANCE;
    }

    public final void invoke(b4a b4a) {
        d4a d4a;
        Intrinsics.checkNotNullParameter(b4a, "$this$withRenderingOnce");
        px pxVar = this.this$0;
        a4a a4a = pxVar.o;
        if (a4a != null && (d4a = pxVar.q) != null) {
            b4a.a.e(b4a, a4a, d4a, true, false, 24);
            px pxVar2 = this.this$0;
            pxVar2.q = null;
            pxVar2.o = null;
        }
    }
}
