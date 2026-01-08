package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailOverlayManger.kt */
/* loaded from: classes9.dex */
public final class se5 extends Lambda implements Function1<lpf, Unit> {
    final /* synthetic */ AppUiResponder.b $config;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public se5(AppUiResponder.b bVar) {
        super(1);
        this.$config = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(lpf lpf) {
        invoke(lpf);
        return Unit.INSTANCE;
    }

    public final void invoke(lpf lpf) {
        Intrinsics.checkNotNullParameter(lpf, "it");
        AppUiResponder.b bVar = this.$config;
        lpf.getClass();
        Intrinsics.checkNotNullParameter(bVar, "config");
        lpf.t.set(-1);
        lpf.f();
        lpf.k().a(bVar);
        boolean b = bVar.e.b();
        if ((bVar.g.b() || b) && !lpf.q() && lpf.j()) {
            lpf.h = lpf.q();
            lpf.i().g(false);
        }
        if (lpf.q()) {
            boolean z = bVar.f14055a.b() || bVar.b.b();
            if (b || z || bVar.i.b() || bVar.h.b()) {
                lpf.h = lpf.q();
                lpf.i().h(false);
            }
        }
    }
}
