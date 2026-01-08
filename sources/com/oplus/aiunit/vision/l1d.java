package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogInterceptors.kt */
/* loaded from: classes8.dex */
public final class l1d implements d3a<ai5> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j1d f6584a;

    public l1d(j1d j1d) {
        this.f6584a = j1d;
    }

    @Override // com.oplus.aiunit.vision.d3a
    public final void a(y2a y2a) {
        Intrinsics.checkNotNullParameter((ai5) y2a, "alert");
        vid.g(true);
        ei5 ei5 = this.f6584a.f;
        if (ei5 != null) {
            ei5.b();
        }
    }
}
