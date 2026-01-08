package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class icf implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mcf f5446a;

    public /* synthetic */ icf(mcf mcf) {
        this.f5446a = mcf;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        mcf mcf = this.f5446a;
        Intrinsics.checkNotNullParameter(mcf, "this$0");
        if (booleanValue) {
            mcf.c.T().q("cloud", false);
        } else if (Intrinsics.areEqual(mcf.l.getValue(), Boolean.TRUE)) {
            mcf.c.T().q("cloud", true);
        }
        bd2.g(mcf.l, Boolean.valueOf(booleanValue));
    }
}
