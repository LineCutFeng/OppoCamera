package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.liftandshift.EffectState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class dqb implements wy0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ rqb f3379a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ dqb(rqb rqb, arb arb) {
        this.f3379a = rqb;
        this.b = arb;
    }

    @Override // com.oplus.aiunit.vision.wy0
    public final void a() {
        rqb rqb = this.f3379a;
        Intrinsics.checkNotNullParameter(rqb, "this$0");
        Function0 function0 = this.b;
        Intrinsics.checkNotNullParameter(function0, "$callback");
        kg8.i("LnSEffectImpl_Domestic", new zqb(rqb), 2);
        if (rqb.q != fqb.DRAG_CANCEL && rqb.p == EffectState.SHOW) {
            function0.invoke();
        }
    }
}
