package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a3a;
import com.oplus.channel.client.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlertChainManager.kt */
/* loaded from: classes8.dex */
public final class wn0<D> {

    /* renamed from: a  reason: collision with root package name */
    public final a3a.a.AbstractC0081a<D, ? extends a3a.a<D>> f11771a;
    public a3a.a<D> b;

    public wn0(a3a.a.AbstractC0081a<D, ? extends a3a.a<D>> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
        this.f11771a = aVar;
    }

    public final void a(um1 um1) {
        Intrinsics.checkNotNullParameter(um1, "interceptor");
        a3a.a.AbstractC0081a<D, ? extends a3a.a<D>> aVar = this.f11771a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(um1, "interceptor");
        aVar.b.add(um1);
    }

    public final void b(vn0<D> vn0) {
        a3a.a.AbstractC0081a<D, ? extends a3a.a<D>> aVar = this.f11771a;
        ofi a2 = aVar.a();
        a2.a(aVar.f1770a, vn0);
        this.b = a2;
    }

    public final void c(z2a z2a) {
        Intrinsics.checkNotNullParameter(z2a, Constants.METHOD_CALLBACK);
        a3a.a.AbstractC0081a<D, ? extends a3a.a<D>> aVar = this.f11771a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(z2a, Constants.METHOD_CALLBACK);
        aVar.f1770a = z2a;
    }
}
