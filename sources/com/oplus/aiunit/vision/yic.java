package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nwb;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class yic implements nwb.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2 f12566a;

    public /* synthetic */ yic(ecm ecm) {
        this.f12566a = ecm;
    }

    @Override // com.oplus.aiunit.vision.nwb.a
    public final void a(double d, double d2) {
        Function2 function2 = this.f12566a;
        Intrinsics.checkNotNullParameter(function2, "$callback");
        function2.invoke(Double.valueOf(d), Double.valueOf(d2));
    }
}
