package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownsampleAdapter.kt */
/* loaded from: classes8.dex */
public final class du5 {

    /* renamed from: a  reason: collision with root package name */
    public final t8a f3416a;
    public final t8a b;
    public final t8a c;

    public du5() {
        this(0);
    }

    public du5(int i) {
        so4 so4 = new so4();
        ro4 ro4 = new ro4();
        zin zin = new zin();
        Intrinsics.checkNotNullParameter(so4, "imageStrategy");
        Intrinsics.checkNotNullParameter(ro4, "coverStrategy");
        Intrinsics.checkNotNullParameter(zin, "videoStrategy");
        this.f3416a = so4;
        this.b = ro4;
        this.c = zin;
    }
}
