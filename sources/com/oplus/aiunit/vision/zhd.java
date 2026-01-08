package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogInterceptors.kt */
/* loaded from: classes8.dex */
public final class zhd implements d3a<ai5> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bid f13006a;

    public zhd(bid bid) {
        this.f13006a = bid;
    }

    @Override // com.oplus.aiunit.vision.d3a
    public final void a(y2a y2a) {
        Intrinsics.checkNotNullParameter((ai5) y2a, "alert");
        vid.h(true);
        ei5 ei5 = this.f13006a.h;
        if (ei5 != null) {
            ei5.b();
        }
    }
}
