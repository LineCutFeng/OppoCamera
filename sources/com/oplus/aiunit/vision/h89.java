package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GpsLocation.kt */
/* loaded from: classes8.dex */
public final class h89 implements i7a {

    /* renamed from: a  reason: collision with root package name */
    public final long f4964a;
    public final eq4 b;
    public final double c;
    public final double d;

    public h89(long j, double[] dArr, eq4 eq4) {
        Intrinsics.checkNotNullParameter(dArr, "gps");
        Intrinsics.checkNotNullParameter(eq4, GalleryOpenProvider.COLUMN_ADDRESS);
        this.f4964a = j;
        this.b = eq4;
        this.c = dArr[0];
        this.d = dArr[1];
    }

    @Override // com.oplus.aiunit.vision.i7a
    public final String a(boolean z) {
        return this.b.a(z);
    }
}
