package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SDCardMediaCacheManager.kt */
/* loaded from: classes8.dex */
public final class ojc {

    /* renamed from: a  reason: collision with root package name */
    public final long f8084a;
    public final fue b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final String g;

    public ojc(long j, fue fue, int i, int i2, long j2, long j3, String str) {
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(str, "cropInfo");
        this.f8084a = j;
        this.b = fue;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = j3;
        this.g = str;
    }

    public final String toString() {
        return "MediaDataInfo {type:" + this.c + ", dateInSec:" + this.e + ", fileSize:" + this.f + ", path:" + this.b + '}';
    }
}
