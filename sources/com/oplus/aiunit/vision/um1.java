package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a3a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAlertInterceptor.kt */
/* loaded from: classes8.dex */
public abstract class um1<D> implements a3a<D> {

    /* renamed from: a  reason: collision with root package name */
    public a3a.a<D> f10877a;
    public z2a b;
    public y2a c;
    public vn0<D> d;

    @Override // com.oplus.aiunit.vision.a3a
    public void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        this.f10877a = ofi;
        this.b = z2a;
        this.c = y2a;
        this.d = vn0;
        y2a.show();
    }

    @Override // com.oplus.aiunit.vision.a3a
    public void destroy() {
    }
}
