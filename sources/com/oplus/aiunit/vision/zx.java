package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wp4;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionProxyImpl.kt */
/* loaded from: classes10.dex */
public final class zx extends Lambda implements Function1<pzj, Unit> {
    public static final zx INSTANCE = new zx();

    public zx() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(pzj pzj) {
        invoke(pzj);
        return Unit.INSTANCE;
    }

    public final void invoke(pzj pzj) {
        Intrinsics.checkNotNullParameter(pzj, "$this$createSession");
        pzj.f("ai_composition_session");
        pzj.e();
        pzj.d();
        pzj.g(wp4.d.a());
    }
}
