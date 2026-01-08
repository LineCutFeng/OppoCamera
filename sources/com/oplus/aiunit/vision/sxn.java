package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class sxn implements kui {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vxn f10129a;

    public /* synthetic */ sxn(vxn vxn) {
        this.f10129a = vxn;
    }

    @Override // com.oplus.aiunit.vision.kui
    public final Object a(Object[] objArr) {
        v90 v90;
        vxn vxn = this.f10129a;
        Intrinsics.checkNotNullParameter(vxn, "this$0");
        Intrinsics.checkNotNullParameter(objArr, "<anonymous parameter 0>");
        jsn jsn = vxn.q;
        if (jsn == null || (v90 = jsn.k) == null) {
            return null;
        }
        return v90.d;
    }
}
