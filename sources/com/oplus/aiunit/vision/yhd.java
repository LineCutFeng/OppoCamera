package com.oplus.aiunit.vision;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DialogInterceptors.kt */
/* loaded from: classes8.dex */
public final class yhd implements b3a<ai5> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bid f12558a;

    public yhd(bid bid) {
        this.f12558a = bid;
    }

    @Override // com.oplus.aiunit.vision.b3a
    public final void a(y2a y2a) {
        ai5 ai5 = (ai5) y2a;
        Intrinsics.checkNotNullParameter(ai5, "alert");
        bid bid = this.f12558a;
        bid.getClass();
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.i(bid.e, bid.l);
        z2a z2a = bid.b;
        if (z2a != null) {
            z2a.a(ai5.d);
        }
        ei5 ei5 = bid.h;
        if (ei5 != null) {
            ei5.a();
        }
    }
}
