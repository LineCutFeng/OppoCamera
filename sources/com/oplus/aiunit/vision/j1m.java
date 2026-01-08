package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class j1m implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r1m f5718a;

    public /* synthetic */ j1m(r1m r1m) {
        this.f5718a = r1m;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i;
        lj5 lj5 = (lj5) obj;
        r1m r1m = this.f5718a;
        Intrinsics.checkNotNullParameter(r1m, "this$0");
        if (lj5 != null && (i = r1m.p) != -1 && lj5.c.a(i) != null) {
            kg8.z("ThumbLineContract", null, new k2m(r1m));
            qi8.c(l2m.INSTANCE, new m2m(r1m));
        }
    }
}
