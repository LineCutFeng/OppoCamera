package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSCacheKey.kt */
/* loaded from: classes9.dex */
public final class bpb extends lu2 {

    /* renamed from: a  reason: collision with root package name */
    public final Size f2461a;
    public final fue b;
    public final long c;
    public final int d;

    public bpb(Size size, fue fue, long j, int i) {
        Intrinsics.checkNotNullParameter(size, "baseSize");
        Intrinsics.checkNotNullParameter(fue, "filePath");
        this.f2461a = size;
        this.b = fue;
        this.c = j;
        this.d = i;
    }
}
