package com.oplus.aiunit.vision;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogInterceptors.kt */
/* loaded from: classes8.dex */
public final class k1d implements b3a<ai5> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j1d f6124a;

    public k1d(j1d j1d) {
        this.f6124a = j1d;
    }

    @Override // com.oplus.aiunit.vision.b3a
    public final void a(y2a y2a) {
        ai5 ai5 = (ai5) y2a;
        Intrinsics.checkNotNullParameter(ai5, "alert");
        j1d j1d = this.f6124a;
        j1d.getClass();
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.i(j1d.e, j1d.j);
        z2a z2a = j1d.b;
        if (z2a != null) {
            z2a.a(ai5.d);
        }
        ei5 ei5 = j1d.f;
        if (ei5 != null) {
            ei5.a();
        }
    }
}
