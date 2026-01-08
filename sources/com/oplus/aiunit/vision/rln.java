package com.oplus.aiunit.vision;

import androidx.annotation.UiThread;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewControl.kt */
/* loaded from: classes8.dex */
public final class rln {

    /* renamed from: a  reason: collision with root package name */
    public final dmn f9531a;

    public rln(dmn dmn) {
        Intrinsics.checkNotNullParameter(dmn, "viewHolder");
        this.f9531a = dmn;
    }

    @UiThread
    public final void a(tmn tmn) {
        Intrinsics.checkNotNullParameter(tmn, "strategy");
        tmn.a(this.f9531a);
    }
}
